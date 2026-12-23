import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.EnumSet;
import java.util.stream.Collectors;

public final class ServerMain {
    private ServerMain() { }

    static void main(String[] args) throws IOException {
        if (args.length > 0) {
            throw new IllegalArgumentException("ServerMain akzeptiert keine Argumente.");
        }

        Nutzer sabine = new Nutzer(
                "N-001", "Sabine Weber", "12345",
                Collections.emptySet(), Collections.emptySet());
        Nutzer jonas = new Nutzer(
                "N-002", "Jonas Keller", "12345",
                EnumSet.of(RollenTyp.HELFER), EnumSet.of(Fachgebiet.KUECHENGERAETE));
        Reparaturanfrage anfrage = new Reparaturanfrage(
                "A-001",
                LocalDateTime.of(2026, 11, 25, 14, 0),
                "Pumpt kein Wasser und macht laute Geräusche.",
                sabine,
                AnfrageStatus.OFFEN,
                Fachgebiet.KUECHENGERAETE);
        IAnfrageverwaltung anfrageverwaltung =
                new Anfrageverwaltung(new Nutzerverwaltung());
        if (anfrageverwaltung.helferZuweisen(anfrage, jonas) != Zuweisungsergebnis.ERFOLGREICH) {
            throw new IllegalStateException("Der Demo-Helfer konnte der Anfrage nicht zugewiesen werden.");
        }

        Terminverwaltung terminverwaltung = new Terminverwaltung();
        terminverwaltung.terminEintragen(new Diagnosetermin(
                jonas, LocalDateTime.of(2026, 12, 12, 10, 0)));
        terminverwaltung.terminEintragen(new Diagnosetermin(
                jonas, LocalDateTime.of(2026, 12, 12, 11, 0)));
        terminverwaltung.terminEintragen(new Diagnosetermin(
                jonas, LocalDateTime.of(2026, 12, 13, 10, 0)));
        terminverwaltung.terminEintragen(new Diagnosetermin(
                jonas, LocalDateTime.of(2026, 12, 13, 11, 0)));

        SWE1LocalHttpServer server = new SWE1LocalHttpServer();

        server.route("GET", "/api/ping", fields -> {
            if (!fields.isEmpty()) {
                return new SWE1LocalHttpServer.Reply(400, "Diese Route akzeptiert keine Parameter.");
            }
            return new SWE1LocalHttpServer.Reply(200, "bereit");
        });

        server.route("GET", "/api/termine", fields -> {
            if (!fields.isEmpty()) {
                return new SWE1LocalHttpServer.Reply(400, "Diese Route akzeptiert keine Parameter.");
            }
            String termine = terminverwaltung.freieTermineFuer(anfrage).stream()
                    .map(termin -> termin.getZeitpunkt().toString())
                    .collect(Collectors.joining("\n"));
            return new SWE1LocalHttpServer.Reply(200, termine);
        });

        server.route("GET", "/api/helferprofil", fields -> {
            if (!fields.isEmpty()) {
                return new SWE1LocalHttpServer.Reply(400, "Diese Route akzeptiert keine Parameter.");
            }
            String profil = String.join("\n",
                    jonas.getName(),
                    "Küchengeräte",
                    "4,8");
            return new SWE1LocalHttpServer.Reply(200, profil);
        });

        server.route("GET", "/api/termin-ort", fields -> {
            if (!fields.isEmpty()) {
                return new SWE1LocalHttpServer.Reply(400, "Diese Route akzeptiert keine Parameter.");
            }
            return new SWE1LocalHttpServer.Reply(200, "Werkstatt des Repair Cafés");
        });

        server.route("POST", "/api/termin-buchen", fields -> {
            if (fields.size() != 1 || !fields.containsKey("zeitpunkt")) {
                return new SWE1LocalHttpServer.Reply(400, "Erwartet wird das Feld zeitpunkt.");
            }

            LocalDateTime zeitpunkt;
            try {
                zeitpunkt = LocalDateTime.parse(fields.get("zeitpunkt"));
            } catch (DateTimeParseException invalidDateTime) {
                return new SWE1LocalHttpServer.Reply(400, "Der Zeitpunkt ist ungültig.");
            }

            Terminbuchungsergebnis ergebnis =
                    terminverwaltung.bucheDiagnosetermin(anfrage, zeitpunkt);
            return switch (ergebnis) {
                case ERFOLGREICH -> {
                    String formatierterTermin = zeitpunkt.format(
                            DateTimeFormatter.ofPattern("dd.MM.yyyy 'um' HH:mm 'Uhr'"));
                    yield new SWE1LocalHttpServer.Reply(
                            200, "Termin erfolgreich gebucht: " + formatierterTermin
                                    + " bei " + jonas.getName()
                                    + ". Status der Reparaturanfrage: Diagnosetermin vereinbart."
                                    + " Termin im Helferkalender vermerkt.");
                }
                case TERMIN_NICHT_MEHR_FREI -> new SWE1LocalHttpServer.Reply(
                        409, "Dieser Termin ist leider nicht mehr frei.");
                case TERMIN_NICHT_VERFUEGBAR -> new SWE1LocalHttpServer.Reply(
                        404, "Der Termin ist nicht verfügbar.");
            };
        });

        server.start();
    }
}