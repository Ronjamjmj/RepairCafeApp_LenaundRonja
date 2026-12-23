import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class DemoSMSAnbindung implements ISMSAnbindung {
    private final List<String> protokoll = new ArrayList<>();

    @Override
    public synchronized void buchungsbestätigungVersenden(
            Reparaturanfrage anfrage,
            Diagnosetermin termin) {
        Objects.requireNonNull(anfrage);
        Objects.requireNonNull(termin);
        String ereignis = "SMS-Bestätigung für Anfrage " + anfrage.getAnfrageId()
                + ": Termin am " + termin.getZeitpunkt()
                + " bei " + termin.getHelfer().getName();
        protokoll.add(ereignis);
        System.out.println("Demo-SMS: " + ereignis);
    }

    public synchronized List<String> getProtokoll() {
        return List.copyOf(protokoll);
    }
}
