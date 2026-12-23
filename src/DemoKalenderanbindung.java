import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class DemoKalenderanbindung implements IKalenderanbindung {
    private final List<String> protokoll = new ArrayList<>();

    @Override
    public synchronized void terminEintragen(
            Reparaturanfrage anfrage,
            Diagnosetermin termin) {
        Objects.requireNonNull(anfrage);
        Objects.requireNonNull(termin);
        String ereignis = "Kalendereintrag für Anfrage " + anfrage.getAnfrageId()
                + ": " + termin.getZeitpunkt()
                + " bei " + termin.getHelfer().getName();
        protokoll.add(ereignis);
        System.out.println("Demo-Kalender: " + ereignis);
    }

    public synchronized List<String> getProtokoll() {
        return List.copyOf(protokoll);
    }
}
