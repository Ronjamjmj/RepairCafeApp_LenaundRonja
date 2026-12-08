# Übung 7 – Agile Planung und Klick-Prototyp, WS 2026/27

Software Engineering 1 · Prof. Dr. Sebastian Dünnebeil · Hochschule München

Sie planen die Weiterentwicklung Ihrer Fallstudie (Fundbüro-Anwendung, Verleih-Plattform oder Repair Café) auf Grundlage Ihrer Anforderungen und Ihrer Java-Anwendung. In dieser Übung bleiben Sprints und Releases geplant. Sie implementieren ausschließlich den Klick-Prototypen.

**Bearbeiten Sie Aufgaben 1 und 2 ohne KI.** In Aufgabe 3 darf Copilot die Oberfläche technisch und gestalterisch umsetzen. Die fachliche Auswahl und Bewertung liegen beim Team. Technische KI-Hilfe bei Git, der Entwicklungsumgebung und der lokalen Ausführung des Prototyps ist freigegeben.

## Start im Team-Repository

Übernehmen Sie die Lehrvorlage in Ihrem bestehenden Team-Repository gemäß der [Git-Anleitung](git-teamarbeit.md#vor-jeder-übung-vorlage-übernehmen-und-branch-anlegen). Verwenden Sie beispielsweise `uebung-07-team` als gemeinsamen Übungsbranch.

## Aufgabe 1 – Product Backlog erstellen und ersten Sprint planen

1. Formulieren Sie aus Ihrer Vision ein **Produktziel**. Leiten Sie aus Ihren User Stories Backlog-Items ab. Geben Sie jedem Item eine ID und verweisen Sie auf die zugehörigen Story- und Anforderungs-IDs in `docs/01-anforderungen/`. Fehlt eine ID, genügt ein Verweis auf Datei und Abschnitt. Halten Sie anhand Ihres Java-Stands fest, was nutzbar ist, was bisher nur simuliert wird und welche Arbeit offen ist.
2. Ordnen Sie die offenen Items nach Nutzernutzen und Abhängigkeiten. Schätzen Sie den relativen Restaufwand der Items für die ersten Sprints in Story Points. Wählen Sie ein gut verstandenes Item als Vergleich, etwa mit 2 Punkten, und schätzen Sie die anderen relativ dazu (z. B. mit 1, 2, 3, 5 oder 8 Punkten). Teilen Sie zu große Items in kleinere, für sich nutzbare Teile. Weiter entfernte Items können zunächst grob bleiben.
3. Formulieren Sie ein **Sprint-Ziel** für die erste Woche. Wählen Sie nur so viel Arbeit, wie Sie zu zweit in der verfügbaren Zeit und mit dem begrenzten KI-Budget voraussichtlich umsetzen und testen können. Ein kleines Item kann dafür genügen. Notieren Sie Ihre Annahmen.

Halten Sie im **Sprint Backlog** das Sprint-Ziel, die ausgewählten Item-IDs und die Schritte für Implementierung, Integration und Tests fest. Nutzen Sie die zugehörigen Stories und Akzeptanzkriterien und ergänzen Sie fehlende Kriterien bei Bedarf selbst.

Vereinbaren und dokumentieren Sie dort eine gemeinsame **Definition of Done** für alle Inkremente, etwa lauffähig integriert, Akzeptanzkriterien nachweislich erfüllt und im Team-Repository gesichert. Nur Arbeit, die diese Kriterien erfüllt, gehört zum nutzbaren Produktinkrement.

## Aufgabe 2 – Release-Plan erstellen

1. Übernehmen Sie Sprint 1 aus Ihrem Sprint Backlog. Ordnen Sie die weiteren Items für die geplanten Releases einwöchigen Sprints zu. Nutzen Sie dieselben Annahmen zur Arbeitszeit und zum KI-Budget. Die Story Points aus Sprint 1 geben Ihnen einen vorläufigen Richtwert, den Sie nach dem ersten umgesetzten Sprint überprüfen können.
2. Planen Sie mindestens zwei Releases (`R1`, `R2`), jeweils mit einem konkreten Nutzervorteil. Wählen Sie für `R1` einen kleinen, durchgängigen Nutzerablauf. Für `R2` genügt eine grobe Planung. Halten Sie je Release den voraussichtlichen Sprint der Bereitstellung, die neu hinzukommenden Items und die dafür relevanten, bereits nutzbaren Funktionen fest. Verweisen Sie mit den Item-IDs auf das Product Backlog. Dort stehen die Verweise auf die Anforderungen.

Ein Release kann fertige Arbeit aus mehreren Sprints bündeln. Ein nutzbares Inkrement kann auch früher bereitgestellt werden. Passen Sie die Planung später an den tatsächlichen Fortschritt und an Nutzerfeedback an.

## Aufgabe 3 – HTML-Klick-Prototyp für R1 erstellen

Legen Sie im Team fest, mit welchen Ansichten und Interaktionen Sie den gewählten Nutzerablauf zeigen und welche User Stories und Akzeptanzkriterien dafür relevant sind. Der Prototyp simuliert diesen Ablauf mit Beispieldaten für frühes Nutzerfeedback. Ein Produktinkrement entsteht durch nutzbare, integrierte und nach der Definition of Done geprüfte Umsetzung in Ihrer Anwendung.

### Mit Copilot starten

Starten Sie im IDE-Terminal Ihres Team-Repositorys `copilot`. Ersetzen Sie die Angaben in eckigen Klammern durch Ihre Auswahl und passen Sie bei Bedarf die Dateinamen an. Mit `@` und **Tab** können Sie Dateipfade auswählen.

```text
Erstelle einen einfachen HTML-Klick-Prototypen für R1 aus @docs/07-agile-planung/release-plan.md.
Nutze nur die R1-Items aus @docs/07-agile-planung/product-backlog.md und unsere Stories
und Akzeptanzkriterien aus [@Dateipfade und relevante IDs oder Abschnitte].
Zeige [unseren gewählten Ablauf] mit klickbarer Navigation und simulierten Interaktionen
mit Beispieldaten. Ergänze keine fachlichen Regeln oder Funktionen.
Schreibe nur in prototype/. prototype/index.html muss direkt im Browser laufen.
Nutze HTML, CSS und bei Bedarf einfaches JavaScript, ohne Frameworks, npm, Build-Werkzeuge,
externe Dienste, Datenbank oder Java-Backend. Fehlen fachliche Angaben, frage kurz nach.
```

Öffnen Sie `prototype/index.html` per Doppelklick im Browser und spielen Sie den Ablauf durch. Prüfen Sie im Team, ob er zu Ihrer Auswahl passt und verständlich ist. Halten Sie mindestens eine Erkenntnis oder Verbesserungsidee fest.

## Abgabe

Legen Sie die Ergebnisdateien im Team-Repository an. Für die Planung genügen einfache Tabellen und Stichpunkte. Die Dateinamen unter `docs/` sind Empfehlungen.

```text
docs/07-agile-planung/
  product-backlog.md
  sprint-backlog.md       # mit Definition of Done
  release-plan.md
  prototyp-reflexion.md
prototype/
  index.html
```

Verwenden Sie den üblichen [Pull-Request- und Team-Review-Ablauf](git-teamarbeit.md#nach-der-übung-pull-request-und-review).
