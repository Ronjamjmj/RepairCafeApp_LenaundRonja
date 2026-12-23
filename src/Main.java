import java.time.LocalDateTime;
import java.util.Collections;
import java.util.EnumSet;

void main(String[] args) {
        if (args.length > 0) {
            System.out.println("Startargumente: " + String.join(", ", args));
        }

        Nutzer sabine = new Nutzer(
                "N-001", "Sabine Weber", "12345",
                Collections.emptySet(), Collections.emptySet());
        Nutzer jonas = new Nutzer(
                "N-002", "Jonas Keller", "12345",
                EnumSet.of(RollenTyp.HELFER), EnumSet.of(Fachgebiet.KUECHENGERAETE));
        Nutzer martin = new Nutzer(
                "N-003", "Martin Braun", "12345",
                EnumSet.of(RollenTyp.HELFER), EnumSet.of(Fachgebiet.ALLGEMEIN));

        Reparaturanfrage anfrage1 = new Reparaturanfrage(
                "A-001",
                LocalDateTime.of(2026, 11, 25, 14, 0),
                "Pumpt kein Wasser und macht laute Geräusche.",
                sabine,
                AnfrageStatus.OFFEN,
                Fachgebiet.KUECHENGERAETE);

        IAnfrageverwaltung anfrageverwaltung =
                new Anfrageverwaltung(new Nutzerverwaltung());

        System.out.println("Helferrolle vorhanden: " + jonas.hatRolle(RollenTyp.HELFER));
        System.out.println("Nicht vorhandene Helferrolle: "
                + sabine.hatRolle(RollenTyp.HILFESUCHENDE));
        testeHauptfall(anfrageverwaltung, anfrage1, jonas);
        testeFehlerfall(anfrageverwaltung, martin);
        testeDiagnoseterminBuchen(anfrage1, jonas);
    }

    void testeHauptfall(
            IAnfrageverwaltung anfrageverwaltung,
            Reparaturanfrage anfrage,
            Nutzer passenderHelfer) {
        Zuweisungsergebnis ergebnis =
                anfrageverwaltung.helferZuweisen(anfrage, passenderHelfer);
        pruefe(ergebnis == Zuweisungsergebnis.ERFOLGREICH,
                "Hauptfall liefert erfolgreiches Ergebnis");
        pruefe(anfrage.getStatus() == AnfrageStatus.ZUGEWIESEN,
                "Hauptfall setzt den Status auf ZUGEWIESEN");
        pruefe(anfrage.getHelfer() == passenderHelfer,
                "Hauptfall weist den ausgewählten Helfer zu");

        System.out.println("Hauptfall: " + ergebnis);
        System.out.println("Status: " + anfrage.getStatus());
        System.out.println("Zugewiesener Helfer: " + anfrage.getHelfer().getName());
    }

    void testeFehlerfall(
            IAnfrageverwaltung anfrageverwaltung,
            Nutzer unpassenderHelfer) {
        Reparaturanfrage neueAnfrage = new Reparaturanfrage(
                "A-002",
                LocalDateTime.of(2026, 11, 26, 15, 0),
                "Ofen heizt nicht.",
                new Nutzer("N-004", "Sabine Muster", "12345",
                        Collections.emptySet(), Collections.emptySet()),
                AnfrageStatus.OFFEN,
                Fachgebiet.KUECHENGERAETE);

        Zuweisungsergebnis ergebnis =
                anfrageverwaltung.helferZuweisen(neueAnfrage, unpassenderHelfer);
        pruefe(ergebnis == Zuweisungsergebnis.KEIN_GEEIGNETER_HELFER,
                "Alternativfall erkennt fehlende passende Qualifikation");
        pruefe(neueAnfrage.getStatus() == AnfrageStatus.OFFEN,
                "Alternativfall lässt den Status unverändert");
        pruefe(neueAnfrage.getHelfer() == null,
                "Alternativfall weist keinen Helfer zu");

        System.out.println("Alternativfall: " + ergebnis);
        System.out.println("Status bleibt: " + neueAnfrage.getStatus());
        System.out.println("Helfer bleibt leer: " + (neueAnfrage.getHelfer() == null));
        System.out.println("Kontaktverweis (Simulation): Bitte wenden Sie sich an "
                + "einen professionellen Reparaturbetrieb oder den Hersteller.");
    }

    void testeDiagnoseterminBuchen(
            Reparaturanfrage anfrage,
            Nutzer zugewiesenerHelfer) {
        DemoKalenderanbindung demoKalender = new DemoKalenderanbindung();
        DemoSMSAnbindung demoSMS = new DemoSMSAnbindung();
        DemoBenachrichtigungsversand demoBenachrichtigungsversand =
                new DemoBenachrichtigungsversand(demoKalender, demoSMS);
        Terminverwaltung terminverwaltung =
                new Terminverwaltung(demoBenachrichtigungsversand);
        LocalDateTime gewaehlterZeitpunkt = LocalDateTime.of(2026, 12, 12, 10, 0);
        LocalDateTime weitererZeitpunkt = LocalDateTime.of(2026, 12, 12, 11, 0);
        terminverwaltung.terminEintragen(
                new Diagnosetermin(zugewiesenerHelfer, gewaehlterZeitpunkt));
        terminverwaltung.terminEintragen(
                new Diagnosetermin(zugewiesenerHelfer, weitererZeitpunkt));

        System.out.println("Freie Diagnosetermine: "
                + terminverwaltung.freieTermineFuer(anfrage));
        Terminbuchungsergebnis ergebnis =
                terminverwaltung.bucheDiagnosetermin(anfrage, gewaehlterZeitpunkt);
        pruefe(ergebnis == Terminbuchungsergebnis.ERFOLGREICH,
                "Buchung eines freien Diagnosetermins gelingt");
        pruefe(anfrage.getStatus() == AnfrageStatus.DIAGNOSETERMIN_VEREINBART,
                "Buchung setzt den Status auf DIAGNOSETERMIN_VEREINBART");
        pruefe(terminverwaltung.termineImKalender(zugewiesenerHelfer).size() == 1,
                "Gebuchter Diagnosetermin steht im Helferkalender");
        pruefe(demoBenachrichtigungsversand.getProtokoll().size() == 1,
                "Terminbuchung wird an die Benachrichtigungsschnittstelle übergeben");
        pruefe(demoKalender.getProtokoll().size() == 1,
                "Terminbuchung wird an die Demo-Kalenderschnittstelle übergeben");
        pruefe(demoSMS.getProtokoll().size() == 1,
                "Terminbuchung wird an die Demo-SMS-Schnittstelle übergeben");
        System.out.println("Buchungsbestätigung (Konsolensimulation): "
                + ergebnis + " – " + gewaehlterZeitpunkt);

        Reparaturanfrage zweiteAnfrage = new Reparaturanfrage(
                "A-003",
                LocalDateTime.of(2026, 12, 9, 12, 0),
                "Kaffeemaschine heizt nicht.",
                new Nutzer("N-005", "Testperson", "12345",
                        Collections.emptySet(), Collections.emptySet()),
                AnfrageStatus.OFFEN,
                anfrage.getFachgebiet());
        zweiteAnfrage.helferZuweisen(zugewiesenerHelfer);

        Terminbuchungsergebnis konflikt =
                terminverwaltung.bucheDiagnosetermin(zweiteAnfrage, gewaehlterZeitpunkt);
        pruefe(konflikt == Terminbuchungsergebnis.TERMIN_NICHT_MEHR_FREI,
                "Bereits gebuchter Diagnosetermin kann nicht doppelt gebucht werden");
        pruefe(zweiteAnfrage.getStatus() == AnfrageStatus.OFFEN,
                "Fehlgeschlagene Buchung lässt den Status unverändert");
        System.out.println("Konfliktmeldung: Dieser Termin ist leider nicht mehr frei.");
        System.out.println("Aktualisierte freie Termine: "
                + terminverwaltung.freieTermineFuer(zweiteAnfrage));
    }

    void pruefe(boolean bedingung, String erwartung) {
        if (!bedingung) {
            throw new AssertionError("Test fehlgeschlagen: " + erwartung);
        }
    }
