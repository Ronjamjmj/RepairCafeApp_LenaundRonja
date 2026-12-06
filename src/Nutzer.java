import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Nutzer {
    private final String nutzerId;
    private final String name;
    private final String postleitzahl;
    private final Set<RollenTyp> rollen;
    private final Set<Fachgebiet> fachgebiete;

    public Nutzer(
            String nutzerId,
            String name,
            String postleitzahl,
            Set<RollenTyp> rollen,
            Set<Fachgebiet> fachgebiete) {
        this.nutzerId = Objects.requireNonNull(nutzerId);
        this.name = Objects.requireNonNull(name);
        this.postleitzahl = Objects.requireNonNull(postleitzahl);
        this.rollen = new HashSet<>(Objects.requireNonNull(rollen));
        this.fachgebiete = new HashSet<>(Objects.requireNonNull(fachgebiete));
    }

    public boolean registrieren() {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }

    public boolean hatRolle(RollenTyp rolle) {
        return rollen.contains(rolle);
    }

    public boolean hatFachgebiet(Fachgebiet fachgebiet) {
        return fachgebiete.contains(fachgebiet);
    }

    public String getName() {
        return name;
    }

    public String getNutzerId() {
        return nutzerId;
    }

    public String getPostleitzahl() {
        return postleitzahl;
    }

    public double berechneDurchschnitt() {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }
}
