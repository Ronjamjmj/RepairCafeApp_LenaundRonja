Software Engineering 1 · Wintersemester 2026/2027

# Übungsblatt 6

Prof. Dr. Sebastian Dünnebeil, Hochschule München

Sie modellieren einen Ablauf Ihrer Fallstudie, entwickeln Ihre Java-Anwendung mit GitHub Copilot weiter und vergleichen anschließend Ihr fachliches Modell mit einem aus dem Code abgeleiteten Aktivitätsdiagramm.

## Aufgabe 1 – Erstellen Sie ein UML-Aktivitätsdiagramm

Wählen Sie anhand Ihres strukturierten Anwendungsfalls und Ihrer Anforderungen einen zentralen Ablauf. Wählen Sie möglichst einen Ablauf, der bereits teilweise implementiert ist oder sich in dieser Übung in einem kleinen Ausschnitt umsetzen lässt. Beispiele sind die Rückgabe eines Fundgegenstands, die Reservierung eines Gegenstands oder die Vereinbarung eines Reparaturtermins.

- Ordnen Sie die Aktionen und verbinden Sie sie durch Kontrollflüsse. Ergänzen Sie einen Initialknoten und geeignete Endknoten.
- Modellieren Sie den Hauptablauf und mindestens einen Alternativ- oder Fehlerfall. Beschriften Sie die ausgehenden Pfade an Entscheidungen mit Bedingungen und führen Sie Pfade bei Bedarf zusammen. Verwenden Sie Wiederholungen und Parallelität, wenn der Ablauf sie erfordert.
- Ordnen Sie die Aktionen mit Aktivitätspartitionen (Swimlanes) den beteiligten Akteuren und Systemen zu.

Erstellen und prüfen Sie das Diagramm **ohne KI** auf Papier oder in einem Werkzeug wie Miro. Bewahren Sie es für den Vergleich auf. Die Ablage im GitHub-Repository ist freiwillig. Geben Sie das Diagramm in keiner Aufgabe an Copilot weiter.

## Aufgabe 2 – Verbessern und erweitern Sie Ihren Java-Code

Entwickeln Sie Ihre Java-Anwendung aus Übung 4 anhand Ihrer Anforderungen und der Klassen- und Komponentendiagramme aus Übung 5 weiter. Wählen Sie aus dem Ablauf in Aufgabe 1 einen kleinen, zusammenhängenden Ausschnitt mit einem Hauptablauf und einem Alternativ- oder Fehlerfall. Eine Java-Konsolenanwendung mit der Standardbibliothek und Daten im Speicher genügt. Komponenten können Sie durch zusammengehörige Klassen mit einer klaren Schnittstelle abbilden.

### Mit Copilot starten

Übernehmen Sie die Lehrvorlage gemäß der [Git-Anleitung](git-teamarbeit.md#vor-jeder-übung-vorlage-übernehmen-und-branch-anlegen) und starten Sie einmal Ihre [bisherige Java-Anwendung](uebung-04.md#intellij-idea-standardweg). Legen Sie für beide Testfälle vorab die Ausgangslage, Eingabe und das erwartete Ergebnis fest.

Starten Sie im Terminal Ihres Team-Repositorys `copilot`. Ersetzen Sie im Auftrag die Platzhalter und fügen Sie die relevanten Anforderungen und beide Diagramme aus Übung 5 mit `@Dateipfad` hinzu. Wählen Sie den passenden Pfad mit **Tab** und prüfen Sie, ob beide Diagramme als Bildanhänge erscheinen.

```text
Verbessere unseren Java-Code unter src/ für [Anwendungsfall und kleiner Ausschnitt].
Nutze den relevanten Code sowie [@Anforderungen] [@Klassendiagramm] [@Komponentendiagramm].
Achte auf Klassenverantwortlichkeiten, Kapselung und Assoziationen.
Nutze Vererbung, Schnittstellen und Komponentengrenzen dort, wo sie dem Ablauf dienen.
Setze passende technische Verbesserungen um. Stimme Änderungen fachlicher Regeln vorher mit uns ab.
Arbeite mit der Java-Standardbibliothek und kennzeichne Simulationen.
Ergänze in Main.java diese Tests [Hauptfall und Alternativ- oder Fehlerfall mit Ausgangslage, Eingaben und Soll-Ergebnissen].
Kompiliere nach out/ und teste die Anwendung. Halte Vorschläge einschließlich zurückgestellter Ideen,
Änderungen, Modellabweichungen, Gründe und tatsächlich ausgeführte Tests kurz in
docs/06-aktivitaetsdiagramm/implementierungsprotokoll.md fest.
Belasse die Modelle und Anforderungen im ursprünglichen Stand.
```

Starten Sie `Main.java` selbst und vergleichen Sie die Ausgaben mit Ihren Erwartungen. Korrigieren Sie Fehler und wiederholen Sie die betroffenen Tests. Erklären Sie sich im Team, wo die Fachlogik liegt und wie die Konzepte aus Übung 5 im Code sichtbar werden. Halten Sie kurz fest, warum ein Konzept aus Ihrem Entwurf gegebenenfalls entfällt. Prüfen Sie das Protokoll und sichern Sie Code und Protokoll in einem Commit.

## Aufgabe 3 – Leiten Sie ein Aktivitätsdiagramm mit PlantUML aus dem Code ab

Die Ableitung eines Modells aus einer Implementierung heißt Reverse Engineering. Starten Sie eine **neue Copilot-Sitzung** und geben Sie nur den relevanten Code an.

```text
Erstelle für [Anwendungsfall und Ausschnitt] ein PlantUML-Aktivitätsdiagramm aus
[relevante Java-Dateien]. Beginne bei [Klasse.Methode oder Abschnitt in Main.java].
Zeige einen Durchlauf der Fachlogik mit den tatsächlich implementierten Aktionen,
Entscheidungen, Schleifen und Fehlerpfaden. Lass die Testaufrufe weg.
Markiere ausgeführte Simulationen und nenne offene Funktionen nur als Hinweis.
Speichere ausschließlich docs/06-aktivitaetsdiagramm/aktivitaet-ist.puml.
```

### PlantUML anzeigen und exportieren

Öffnen Sie die `.puml`-Datei in der IDE, zum Beispiel mit dem [PlantUML-Plugin für IntelliJ](https://plugins.jetbrains.com/plugin/7017-plantuml4idea/), und exportieren Sie das Diagramm als PNG oder SVG. Falls die Vorschau in der IDE fehlt, können Sie die Datei auch [im Terminal mit PlantUML rendern](https://plantuml.com/command-line). Prüfen Sie die Darstellung anhand des Codes.

Vergleichen Sie beide Diagramme **ohne KI**. Was stimmt überein, was fehlt oder wurde anders umgesetzt? Halten Sie mindestens **drei konkrete Beobachtungen** fest und bewerten Sie jede kurz. Ist eine Abweichung zum Beispiel eine sinnvolle Vereinfachung oder ein möglicher Fehler?

## Abgabe

Sichern Sie den verbesserten Java-Code mit ausführbarer `src/Main.java` und diese Dateien unter `docs/06-aktivitaetsdiagramm/` im Team-Repository.

- `implementierungsprotokoll.md`
- `aktivitaet-ist.puml` und das gerenderte Bild als PNG oder SVG
- Die Vergleichsergebnisse, beispielsweise in `vergleich.md`

Verwenden Sie den üblichen [Pull-Request- und Team-Review-Ablauf](git-teamarbeit.md#nach-der-übung-pull-request-und-review).
