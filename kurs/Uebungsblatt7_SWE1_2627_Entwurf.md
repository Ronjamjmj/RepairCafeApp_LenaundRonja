Software Engineering 1  
Wintersemester 2026/2027

# Übungsblatt 7

Prof. Dr. Sebastian Dünnebeil, Hochschule München

In dieser Übung planen Sie die agile Weiterentwicklung Ihrer Fallstudie (Fundbüro-Anwendung, Verleih-Plattform oder Repair Café). Auf Grundlage Ihrer bisherigen Anforderungen und Ihrer Java-Anwendung planen Sie erste Produktinkremente und Releases. Anschließend erstellen Sie einen Klick-Prototypen, um das geplante erste Release für potenzielle Nutzer anschaulich zu machen.

Bearbeiten Sie Aufgaben 1 und 2 eigenständig im Team ohne KI. In Aufgabe 3 ist Copilot für die technische und gestalterische Umsetzung des Prototyps ausdrücklich freigegeben. Die fachliche Auswahl und Bewertung bleiben beim Team.

## Aufgabe 1 – Erstellen Sie das Product Backlog und planen Sie den ersten Sprint

1. Formulieren Sie aus Ihrer Vision ein **Produktziel**. Leiten Sie Backlog-Items aus Ihren User Stories ab. Geben Sie jedem Item eine ID und verweisen Sie auf die zugehörigen Anforderungs-IDs. Fehlt einer Anforderung eine ID, genügt ein Verweis auf Datei und Abschnitt. Halten Sie anhand Ihres Java-Stands fest, was schon nutzbar ist, was bisher nur simuliert wird und welcher Aufwand noch offen ist.
2. Ordnen Sie die offenen Items nach Nutzernutzen und Abhängigkeiten. Schätzen Sie den relativen Restaufwand der zur Umsetzung vorgesehenen Items in Story Points (z. B. 1, 2, 3, 5, 8). Teilen Sie zu große Items in kleinere, für sich nutzbare Teile.
3. Formulieren Sie ein **Sprint-Ziel** für die erste Woche. Wählen Sie dazu wenige zusammenhängende Items, die Ihr Zweierteam mit der verfügbaren Arbeitszeit und dem begrenzten KI-Budget voraussichtlich umsetzen und testen könnte. Halten Sie diese Annahmen kurz fest. Story Points vergleichen den Aufwand der Items. Die tatsächliche Arbeitszeit bestimmt, wie viel Sie sich für die Woche zutrauen.

Halten Sie im **Sprint Backlog** das Sprint-Ziel, die ausgewählten Item-IDs und die Umsetzungsschritte für Implementierung, Integration und Tests fest. Nutzen Sie für die ausgewählten Items die zugehörigen User Stories und Akzeptanzkriterien. Ergänzen Sie bei Bedarf fehlende Kriterien selbst.

Vereinbaren und dokumentieren Sie dort auch eine gemeinsame **Definition of Done** für alle Inkremente, etwa lauffähig integriert, Akzeptanzkriterien geprüft und im Team-Repository gesichert. Nur Arbeit, die diese Qualitätskriterien erfüllt, gehört zum nutzbaren Produktinkrement.

## Aufgabe 2 – Erstellen Sie einen Release-Plan

1. Übernehmen Sie Sprint 1 aus Aufgabe 1. Ordnen Sie die weiteren Items für die geplanten Releases einwöchigen Sprints zu. Nutzen Sie dieselben Annahmen zur Arbeitszeit und zum KI-Budget. Leiten Sie daraus mit den Story Points aus Sprint 1 einen vorläufigen Richtwert für weitere Sprints ab.
2. Planen Sie mindestens zwei Releases (`R1`, `R2`) mit jeweils einem konkreten Nutzen. Halten Sie je Release fest, nach welchem Sprint es voraussichtlich bereitgestellt werden kann, welche Items neu hinzukommen und welche bereits nutzbaren Funktionen aus dem bisherigen Stand es einschließt. Verweisen Sie mit den Item-IDs auf das Product Backlog. Dort stehen die Verweise auf die Anforderungen.

Ein Release kann fertige Arbeit aus mehreren Sprints bündeln. Ein nutzbares Inkrement kann auch früher bereitgestellt werden. Passen Sie die Planung später an den tatsächlichen Fortschritt und das Nutzerfeedback an.

## Aufgabe 3 – Erstellen Sie einen Klick-Prototypen Ihres ersten Releases in HTML

Wählen Sie den wichtigsten Nutzerablauf aus `R1`. Legen Sie im Team fest, welche Ansichten und Interaktionen ihn zeigen und welche User Stories und Akzeptanzkriterien dafür relevant sind. Nutzen Sie den [Copilot-Auftrag in der Kursanleitung](uebung-07.md#mit-copilot-starten), um den Ablauf mit Beispieldaten und klickbarer Navigation als einfache Oberfläche darzustellen.

Öffnen Sie `prototype/index.html` direkt im Browser und spielen Sie den Ablauf durch. Prüfen Sie im Team, ob die Darstellung zu Ihrer Auswahl passt und verständlich ist. Halten Sie mindestens eine Erkenntnis oder Verbesserungsidee fest.

Der Klick-Prototyp simuliert die Interaktionen für frühes Nutzerfeedback. Ein Produktinkrement entsteht erst durch nutzbare, integrierte und nach der Definition of Done geprüfte Umsetzung in Ihrer Anwendung.

## Abgabe

Sichern Sie Product Backlog, Sprint Backlog einschließlich Definition of Done, Release-Plan und die kurze Erkenntnis zum Prototypen unter `docs/07-agile-planung/` sowie den HTML-Prototypen unter `prototype/` im bestehenden Team-Repository. In dieser Übung bleiben Sprints und Releases geplant. Sie implementieren ausschließlich den Klick-Prototypen.
