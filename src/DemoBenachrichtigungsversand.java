import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class DemoBenachrichtigungsversand implements IBenachrichtigungsversand {
    private final List<String> protokoll = new ArrayList<>();
    private final IKalenderanbindung kalenderanbindung;
    private final ISMSAnbindung smsAnbindung;

    public DemoBenachrichtigungsversand() {
        this(new DemoKalenderanbindung(), new DemoSMSAnbindung());
    }

    public DemoBenachrichtigungsversand(
            IKalenderanbindung kalenderanbindung,
            ISMSAnbindung smsAnbindung) {
        this.kalenderanbindung = Objects.requireNonNull(kalenderanbindung);
        this.smsAnbindung = Objects.requireNonNull(smsAnbindung);
    }

    @Override
    public synchronized void terminGebucht(Reparaturanfrage anfrage, Diagnosetermin termin) {
        Objects.requireNonNull(anfrage);
        Objects.requireNonNull(termin);
        kalenderanbindung.terminEintragen(anfrage, termin);
        smsAnbindung.buchungsbestätigungVersenden(anfrage, termin);
        String ereignis = "Terminbuchung für Anfrage " + anfrage.getAnfrageId()
                + " bei " + termin.getHelfer().getName()
                + " am " + termin.getZeitpunkt()
                + " an die Kalender-/SMS-Schnittstelle übergeben.";
        protokoll.add(ereignis);
        System.out.println("Demo: " + ereignis + " Kein externer Versand.");
    }

    public synchronized List<String> getProtokoll() {
        return List.copyOf(protokoll);
    }
}
