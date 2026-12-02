import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Reparaturanfrage {
    private final String anfrageId;
    private final LocalDateTime erstelltAm;
    private final String problemBeschreibung;
    private final List<String> fehlerbilder;
    private AnfrageStatus status;
    private final Nutzer ersteller;
    private Nutzer helfer;
    private final Fachgebiet fachgebiet;

    public Reparaturanfrage(
            String anfrageId,
            LocalDateTime erstelltAm,
            String problemBeschreibung,
            Nutzer ersteller,
            AnfrageStatus status) {
        this(anfrageId, erstelltAm, problemBeschreibung, ersteller, status, Fachgebiet.ALLGEMEIN);
    }

    public Reparaturanfrage(
            String anfrageId,
            LocalDateTime erstelltAm,
            String problemBeschreibung,
            Nutzer ersteller,
            AnfrageStatus status,
            Fachgebiet fachgebiet) {
        this.anfrageId = Objects.requireNonNull(anfrageId);
        this.erstelltAm = Objects.requireNonNull(erstelltAm);
        this.problemBeschreibung = Objects.requireNonNull(problemBeschreibung);
        this.ersteller = Objects.requireNonNull(ersteller);
        this.fehlerbilder = new ArrayList<>();
        this.status = Objects.requireNonNull(status);
        this.fachgebiet = Objects.requireNonNull(fachgebiet);
    }

    public void helferZuweisen(Nutzer helfer) {
        this.helfer = Objects.requireNonNull(helfer);
    }

    public void statusAktualisieren(AnfrageStatus neu) {
        this.status = Objects.requireNonNull(neu);
    }

    public String getAnfrageId() {
        return anfrageId;
    }

    public Fachgebiet getFachgebiet() {
        return fachgebiet;
    }

    public AnfrageStatus getStatus() {
        return status;
    }

    public Nutzer getHelfer() {
        return helfer;
    }
}

// Vorläufige, ausdrücklich gewählte Demo-Werte.
enum AnfrageStatus {
    NEU,
    OFFEN,
    ZUGEWIESEN
}
