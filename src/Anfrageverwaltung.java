import java.util.Objects;

public class Anfrageverwaltung implements IAnfrageverwaltung {
    private final INutzerverwaltung nutzerverwaltung;

    public Anfrageverwaltung(INutzerverwaltung nutzerverwaltung) {
        this.nutzerverwaltung = Objects.requireNonNull(nutzerverwaltung);
    }

    @Override
    public Zuweisungsergebnis helferZuweisen(Reparaturanfrage anfrage, Nutzer helfer) {
        Objects.requireNonNull(anfrage);
        Objects.requireNonNull(helfer);

        if (!nutzerverwaltung.istGeeigneterHelfer(helfer, anfrage.getFachgebiet())) {
            return Zuweisungsergebnis.KEIN_GEEIGNETER_HELFER;
        }

        anfrage.helferZuweisen(helfer);
        anfrage.statusAktualisieren(AnfrageStatus.ZUGEWIESEN);
        return Zuweisungsergebnis.ERFOLGREICH;
    }
}
