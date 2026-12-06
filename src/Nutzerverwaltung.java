import java.util.Objects;

public class Nutzerverwaltung implements INutzerverwaltung {
    @Override
    public boolean istGeeigneterHelfer(Nutzer nutzer, Fachgebiet fachgebiet) {
        Objects.requireNonNull(nutzer);
        Objects.requireNonNull(fachgebiet);
        return nutzer.hatRolle(RollenTyp.HELFER)
                && nutzer.hatFachgebiet(fachgebiet);
    }
}
