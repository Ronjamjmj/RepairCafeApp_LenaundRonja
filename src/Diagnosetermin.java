import java.time.LocalDateTime;
import java.util.Objects;

public class Diagnosetermin {
    private final Nutzer helfer;
    private final LocalDateTime zeitpunkt;
    private Reparaturanfrage anfrage;

    public Diagnosetermin(Nutzer helfer, LocalDateTime zeitpunkt) {
        this.helfer = Objects.requireNonNull(helfer);
        this.zeitpunkt = Objects.requireNonNull(zeitpunkt);
    }

    public Nutzer getHelfer() {
        return helfer;
    }

    public LocalDateTime getZeitpunkt() {
        return zeitpunkt;
    }

    public Reparaturanfrage getAnfrage() {
        return anfrage;
    }

    public boolean istFrei() {
        return anfrage == null;
    }

    @Override
    public String toString() {
        return zeitpunkt.toString();
    }

    void buchen(Reparaturanfrage anfrage) {
        if (!istFrei()) {
            throw new IllegalStateException("Der Diagnosetermin ist bereits vergeben.");
        }
        this.anfrage = Objects.requireNonNull(anfrage);
    }
}
