import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Terminverwaltung {
    private final List<Diagnosetermin> termine = new ArrayList<>();
    private final IBenachrichtigungsversand benachrichtigungsversand;

    public Terminverwaltung() {
        this(new DemoBenachrichtigungsversand());
    }

    public Terminverwaltung(IBenachrichtigungsversand benachrichtigungsversand) {
        this.benachrichtigungsversand = Objects.requireNonNull(benachrichtigungsversand);
    }

    public synchronized void terminEintragen(Diagnosetermin termin) {
        Objects.requireNonNull(termin);
        boolean bereitsEingetragen = termine.stream().anyMatch(vorhanden ->
                vorhanden.getHelfer() == termin.getHelfer()
                        && vorhanden.getZeitpunkt().equals(termin.getZeitpunkt()));
        if (bereitsEingetragen) {
            throw new IllegalArgumentException("Der Termin ist bereits eingetragen.");
        }
        termine.add(termin);
    }

    public synchronized List<Diagnosetermin> freieTermineFuer(Reparaturanfrage anfrage) {
        Nutzer helfer = zugewiesenerHelfer(anfrage);
        return termine.stream()
                .filter(Diagnosetermin::istFrei)
                .filter(termin -> termin.getHelfer() == helfer)
                .collect(Collectors.toUnmodifiableList());
    }

    public synchronized Terminbuchungsergebnis bucheDiagnosetermin(
            Reparaturanfrage anfrage,
            LocalDateTime zeitpunkt) {
        Objects.requireNonNull(zeitpunkt);
        Nutzer helfer = zugewiesenerHelfer(anfrage);

        Diagnosetermin termin = termine.stream()
                .filter(eintrag -> eintrag.getHelfer() == helfer)
                .filter(eintrag -> eintrag.getZeitpunkt().equals(zeitpunkt))
                .findFirst()
                .orElse(null);
        if (termin == null) {
            return Terminbuchungsergebnis.TERMIN_NICHT_VERFUEGBAR;
        }
        if (!termin.istFrei()) {
            return Terminbuchungsergebnis.TERMIN_NICHT_MEHR_FREI;
        }

        termin.buchen(anfrage);
        anfrage.statusAktualisieren(AnfrageStatus.DIAGNOSETERMIN_VEREINBART);
        benachrichtigungsversand.terminGebucht(anfrage, termin);
        return Terminbuchungsergebnis.ERFOLGREICH;
    }

    public synchronized List<Diagnosetermin> termineImKalender(Nutzer helfer) {
        Objects.requireNonNull(helfer);
        return termine.stream()
                .filter(termin -> termin.getHelfer() == helfer && !termin.istFrei())
                .collect(Collectors.toUnmodifiableList());
    }

    private Nutzer zugewiesenerHelfer(Reparaturanfrage anfrage) {
        Objects.requireNonNull(anfrage);
        Nutzer helfer = anfrage.getHelfer();
        if (helfer == null) {
            throw new IllegalStateException("Der Anfrage ist noch kein Helfer zugewiesen.");
        }
        return helfer;
    }
}
