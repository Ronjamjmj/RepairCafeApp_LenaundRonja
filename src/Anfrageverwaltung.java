import java.util.Objects;

public class Anfrageverwaltung implements IAnfrageverwaltung {
    private final Nutzerverwaltung nutzerverwaltung;

    public Anfrageverwaltung(Nutzerverwaltung nutzerverwaltung) {
        this.nutzerverwaltung = Objects.requireNonNull(nutzerverwaltung);
    }

    @Override
    public boolean helferZuweisen(Reparaturanfrage anfrage, Nutzer helfer) {
        Objects.requireNonNull(anfrage);
        Objects.requireNonNull(helfer);

        if (!nutzerverwaltung.istGeeigneterHelfer(helfer, anfrage.getFachgebiet())) {
            return false;
        }

        anfrage.helferZuweisen(helfer);
        anfrage.statusAktualisieren(AnfrageStatus.ZUGEWIESEN);
        return true;
    }
}
