# SWE1 – Übungen 3 bis 6, WS 2026/27

## Übung 6 – Einstieg

[Aufgaben](kurs/uebung-06.md) · [Abgabe](kurs/uebung-06.md#abgabe)

1. Erstellen Sie das Soll-Aktivitätsdiagramm eigenständig und bewahren Sie es für den Vergleich auf. Die Ablage im Repository ist freiwillig. Geben Sie das Diagramm nicht an Copilot weiter.
2. Lassen Sie Copilot mit dem [Auftrag auf dem Übungsblatt](kurs/uebung-06.md#mit-copilot-starten) einen kleinen Java-Ablauf weiterentwickeln. Prüfen Sie selbst den Haupt- und den Alternativ- oder Fehlerfall. Committen Sie Code und Protokoll.
3. Leiten Sie in einer neuen Copilot-Sitzung das Ist-Modell aus dem Code ab und exportieren Sie es mit PlantUML. Vergleichen Sie beide Modelle ohne KI und bewerten Sie mindestens drei Beobachtungen. Sichern Sie Ihre Ergebnisse im Team-Repository und öffnen Sie den Pull Request.

## Übung 5 – Einstieg

[Aufgaben](kurs/uebung-05.md) · [Abgabe](kurs/uebung-05.md#abgabe)

1. Verfeinern Sie das Klassendiagramm und erstellen Sie ein Komponentendiagramm mit benötigten und bereitgestellten Schnittstellen. Erstellen und prüfen Sie die Modelle eigenständig.
2. Committen und pushen Sie beide Modellbilder gemeinsam. Starten Sie [/uml-model-review mit beiden Bildanhängen](kurs/uebung-05.md#modell-review-mit-copilot).
3. Besprechen Sie die Fragen im Team und dokumentieren Sie zu mindestens drei Punkten Ihre Antwort, Entscheidung und Begründung. Sichern Sie das Reviewdokument und etwaige eigenständige Modelländerungen in einem weiteren Commit.

## Übung 4 – Einstieg

[Aufgaben](kurs/uebung-04.md) · [Ergebnisse im Team zusammenführen](kurs/uebung-04.md#7-ergebnisse-im-team-zusammenführen)

1. Erstellen und prüfen Sie Ihr Klassendiagramm eigenständig. Sichern Sie es als `docs/04-klassendiagramm/klassendiagramm.png` in einem eigenen Modellierungs-Commit.
2. Starten Sie danach [/model-to-java mit dem Bild](kurs/uebung-04.md#4-mit-einer-lauffähigen-java-version-beginnen). Beginnen Sie mit einer kleinen lauffähigen Java-Version in `src/`.
3. Starten und prüfen Sie `Main.java` selbst. Erklären Sie sich den Code im Team und ergänzen Sie ihn gezielt. Sichern Sie den getesteten Stand getrennt vom Modell und öffnen Sie den Pull Request.

## Übung 3 – Einstieg

[Übungsblatt in Moodle](https://moodle.hm.edu/pluginfile.php/2162747/mod_resource/content/0/U%CC%88bungsblatt3_SWE1_2627.pdf) zum Selbstlesen · [Ablauf im Repository und KI-Freigaben](kurs/uebung-03.md)

1. Wählen Sie eine Ausgangsvision und legen Sie Ihre bisherigen Anforderungen, Personas, Szenarien, User Stories und Anwendungsfälle unter `docs/01-anforderungen/` ab.
2. Prüfen Sie Ihre Texte mit [/requirements-coach](kurs/uebung-03.md#2-anforderungen-analysieren) im Challenge-Modus. Beantworten Sie die Fragen selbst und dokumentieren Sie mindestens drei Erkenntnisse. Extrahieren Sie danach in einer neuen Sitzung mit [/noun-extraction](kurs/uebung-03.md#3-substantive-extrahieren) Begriffe aus den dafür freigegebenen Texten.
3. Werten Sie die Begriffe selbst aus. Erstellen und prüfen Sie Ihr Objekt- und Zustandsdiagramm ohne KI und speichern Sie beides unter `docs/03-objektmodell/`.

## Teamarbeit und Werkzeuge

- **Git** – Die [Git-Anleitung](kurs/git-teamarbeit.md) erklärt die Einrichtung des Team-Repositorys ab Übung 4. [Übernehmen Sie die Lehrvorlage und legen Sie für jede Übung im Team-Repository einen gemeinsamen Branch an](kurs/git-teamarbeit.md#vor-jeder-übung-vorlage-übernehmen-und-branch-anlegen).
- **Copilot** – Öffnen Sie den Repository-Ordner in Ihrer IDE. Starten Sie die in Übung 1 eingerichtete Copilot CLI mit `copilot` im integrierten Terminal. Die einzelnen Übungen erklären, welche Unterstützung und Quellen jeweils freigegeben sind.
- **Java** – Ab Übung 4 starten Sie Ihre Anwendung über [`Main.java` in IntelliJ](kurs/uebung-04.md#intellij-idea-standardweg). Für einen Start über die Kommandozeile nutzen Sie die [Terminal-Anleitung](kurs/uebung-04.md#terminal-als-alternative).

Ihre Ergebnisse liegen in `docs/` und `src/`. Der Kurs pflegt die Regeln, Skills, Übungshinweise und die gemeinsame IntelliJ-Konfiguration. Die Ausgangsvisionen unter `docs/` sind einmaliges Startmaterial.
