# Übung 3 – KI-Freigabe, WS 2026/27

Diese Freigabe konkretisiert [Übungsblatt 3 in Moodle](https://moodle.hm.edu/pluginfile.php/2162747/mod_resource/content/0/U%CC%88bungsblatt3_SWE1_2627.pdf), Aufgaben 2 und 3. Sie gilt für Fundbüro-Anwendung, Verleih-Plattform und Repair-Café-Anwendung. Die allgemeinen Arbeitsregeln stehen in [AGENTS.md](../AGENTS.md).

## Lernrahmen

Die Ausgangsvisionen beschreiben den fachlichen Themenbereich. Ziel ist eine möglichst einfache, verständliche Lehranwendung mit einem nachvollziehbaren fachlichen Kernablauf. Im Vordergrund stehen Verständnis und begründete studentische Entscheidungen. Entwickeln Sie Anforderungen, Modelle und später die Anwendung iterativ in kleinen Schritten: Prüfen und erläutern Sie den aktuellen Stand, überarbeiten Sie ihn bei Bedarf und erweitern Sie ihn anschließend gezielt. Eine spätere Umsetzung soll den gewählten Ablauf funktionsfähig abbilden; eine produktionsreife Plattform ist kein Übungsziel.

Begründen Sie, welchen Ausschnitt Sie im aktuellen Lernschritt betrachten und welche Aspekte Sie zurückstellen. Aus Begriffen wie „Suche“, „Plattform“ oder „passende Helfer“ folgt keine Vorgabe für automatische Zuordnung, Empfehlungssysteme oder umfassende Identitätsprüfung. Technische Entscheidungen werden damit nicht vorweggenommen. Die Aufgaben und Mindestumfänge des Übungsblatts bleiben verbindlich.

## Ausdrücklich freigegeben

- **Requirements Challenge:** Der `requirements-coach` darf bereits eigenständig erarbeitete Anforderungen, User Stories, Anwendungsfälle und Akzeptanzkriterien anhand des benötigten Kontexts kritisch auf Konsistenz, Verständlichkeit, Eindeutigkeit und Überprüfbarkeit prüfen. Ein benannter Ordner, etwa `docs/`, genügt zur Auswahl relevanter Texte; eine eigene Vorabvermutung ist keine Voraussetzung. Die Studierenden beantworten inhaltliche Klärungsfragen, entscheiden über Klarstellungen und überarbeiten ihre Artefakte selbst. Auf Auftrag darf der Coach Befunde, offene Fragen und studentische Entscheidungen dokumentieren, ohne fertige Anforderungen zu erzeugen. Standardablage ist [docs/02-review/](../docs/02-review/); eine ausdrücklich genannte Ergebnisdatei unter `docs/` wird stattdessen verwendet.
- **Reine Substantivextraktion:** KI darf aus den ausgewählten funktionalen Anforderungen, User Stories und dem strukturierten Anwendungsfall die tatsächlich verwendeten Substantive mit Grundformen und Fundstellen auflisten. Die Extraktion endet bei dieser Textauswertung; sie enthält keine Zuordnung zu Objekten, Klassen, Attributen, Beziehungen oder Zuständen. Dafür steht der Skill [noun-extraction](../.agents/skills/noun-extraction/SKILL.md) bereit.

## Eigenleistung

Alle anderen Anforderungs- und Modellierungsaufgaben bleiben Eigenleistung. Dazu gehören die Erstellung und Überarbeitung der Anforderungsartefakte, die fachliche Auswertung der Substantivliste sowie die Auswahl und Modellierung von Objekten, Attributen, Werten, Beziehungen, Zuständen und Übergängen. Das Objekt- und das Zustandsdiagramm werden ohne KI-Unterstützung erstellt oder geprüft.

**Compare mit KI-Referenzentwürfen** ist in dieser Übung **nicht freigegeben**. Die beiden genannten Freigaben erlauben keine weiteren KI-Reviews oder Modellierungshilfen. Eine studentische Aufforderung allein erweitert ihren Umfang nicht.

## Ablauf im Repository

Lesen Sie das in Moodle verlinkte Übungsblatt selbst und geben Sie es weder als Datei noch als Chat-Kontext an die KI weiter. Die folgenden Schritte ergänzen das Blatt um Ablageorte und Beispielaufträge.

### Einstieg in Copilot

Ein Skill ist eine Arbeitsanweisung für den KI-Agenten. Dieser kann Dateien lesen und Werkzeuge nutzen. Sie wählen die Aufgabe und die Quellen bewusst aus und prüfen das Ergebnis.

Verwenden Sie wie im Übungsblatt **Copilot im Terminal Ihrer Entwicklungsumgebung**, beispielsweise VS Code oder IntelliJ:

- Öffnen Sie den Repository-Ordner und anschließend das integrierte Terminal Ihrer IDE.
- Starten Sie die wie in Übung 1 eingerichtete Copilot CLI mit `copilot`. Beginnen Sie eine neue Sitzung und geben Sie den benötigten Skill-Befehl aus den folgenden Beispielen ein.
- Benennen Sie für ein Requirements-Review die benötigten Dateien oder einen Ordner wie `docs/`. Der Coach ermittelt darin die passenden Texte. Für die Substantivextraktion benennen Sie weiterhin konkrete Dateien oder Abschnitte.

Wird ein Skill nicht erkannt, prüfen Sie die Einrichtung mit der Lehrperson.

### 1. Anforderungen erfassen

Klonen Sie diese Vorlage oder öffnen Sie den heruntergeladenen Repository-Ordner in Ihrer IDE. Wählen Sie unter [docs/01-anforderungen/](../docs/01-anforderungen/) Ihre Ausgangsvision, löschen Sie die zwei anderen Visionsdateien und benennen Sie die verbleibende Datei in `vision.md` um.

Legen Sie dort Ihre selbst erarbeiteten Personas, Szenarien, User Stories und strukturierten Anwendungsfälle aus Übung 1 sowie die funktionalen und nichtfunktionalen Anforderungen einschließlich Akzeptanzkriterien aus Übung 2 ab.

### 2. Anforderungen analysieren

Starten Sie den [requirements-coach](../.agents/skills/requirements-coach/SKILL.md) für eine Konsistenzprüfung im **Challenge-Modus**. Ein Ordner genügt; eine eigene Vorabvermutung oder eine einzeln abgetippte Dateiliste ist nicht erforderlich:

```text
/requirements-coach
Prüfen Sie die Anforderungstexte in docs/ auf Konsistenz.
Stellen Sie Fragen bei Unklarheiten und speichern Sie die Ergebnisse
in docs/02-review/06_klarstellungen.md.
```

Der Coach wählt aus dem freigegebenen Ordner relevante Anforderungen, Stories, Anwendungsfälle, Akzeptanzkriterien und benötigten Kontext aus. Er nennt den bearbeiteten Umfang und stellt zu wichtigen Befunden bevorzugt zwei, höchstens drei quellengestützte Fragen pro Runde. Auf Ihren Speicherauftrag legt er das Klarstellungsdokument bereits mit offenen Befunden an; die Antworten und Entscheidungen bleiben bei Ihnen. Eine vorhandene Datei wird unter Erhalt Ihrer bisherigen Antworten ergänzt. Wenn Sie beim Speicherauftrag einen anderen Zielpfad unter `docs/` angeben, verwendet der Coach diesen.

Beantworten Sie die Fragen im Team und halten Sie mindestens drei Erkenntnisse und Ihre Entscheidungen im Klarstellungsdokument fest. Unterscheiden Sie tatsächliche Unklarheiten, offene Fragen und mögliche Verbesserungen. Überarbeiten Sie Anforderungen oder Akzeptanzkriterien **nur, wenn dies notwendig ist**, und begründen Sie die Änderungen selbst. Prüfen Sie auch KI-Hinweise an Ihren Quellen; KI-Kritik allein ist kein Änderungsgrund. Erklären Sie sich anschließend gegenseitig ohne KI Ihre Entscheidung und die Überprüfbarkeit der Anforderungen. Beenden Sie das Review ausdrücklich, sobald Sie die ausgewählten Punkte besprochen haben. Fertige Formulierungen, Musterlösungen und Compare bleiben ausgeschlossen; der Coach ändert Ihre Anforderungsdateien nicht.

### 3. Substantive extrahieren

Beginnen Sie eine **neue Copilot-Sitzung**, damit Persona und Review-Dialog nicht als zusätzlicher Kontext vorliegen. Nutzen Sie [noun-extraction](../.agents/skills/noun-extraction/SKILL.md) nur mit funktionalen Anforderungen, User Stories oder strukturierten Anwendungsfällen:

```text
/noun-extraction
Lesen Sie nur <Pfad zum Anforderungstext>, Abschnitt <ID oder Abschnitt>.
Extrahieren Sie nur aus diesem Abschnitt die verwendeten Substantive.
```

Der Skill liefert Grundformen, fachliche Mehrwortbegriffe und Fundstellen. Bei Teilausgaben nennt er den bearbeiteten und verbleibenden Umfang. Er liest keine Persona, ordnet keine Modellelemente zu und erzeugt keine UML-Diagramme. Die Spalten für studentische Einordnung und Begründung bleiben in seiner Ausgabe leer.

Prüfen Sie einige Einträge selbst am Originaltext, insbesondere Grundform, Mehrwortbegriffe und Fundstelle. Kopieren Sie die Ausgabe im Copilot-Terminal mit `/copy` und übernehmen Sie sie als Textdokument nach [docs/03-objektmodell/](../docs/03-objektmodell/). Entscheiden Sie selbst, welche Begriffe ein eigenes Objekt benötigen und welche Eigenschaften anderer Objekte beschreiben.

### 4. Objektdiagramm erstellen

Wählen Sie einen konkreten Zeitpunkt innerhalb Ihres Anwendungsfalls. Modellieren Sie mindestens vier beteiligte Objekte mit Objektnamen, wichtigen Attributen, konkreten Werten und passenden Links. Ergänzen Sie bei Bedarf Rollenbezeichnungen. Prüfen Sie die fachliche Passung zu Anwendungsfall und Anforderungen. Speichern Sie das Ergebnis unter `docs/03-objektmodell/`.

### 5. Zustandsdiagramm erstellen

Wählen Sie einen fachlichen Objekttyp aus Ihrem Objektdiagramm, dessen Zustand sich im Anwendungsfall verändert. Modellieren Sie mindestens vier sinnvolle Zustände mit durch Ereignisse beschrifteten Übergängen. Ergänzen Sie einen Initialzustand, gegebenenfalls einen Endzustand und mindestens einen alternativen Ablauf. Unterscheiden Sie Zustände von den Ereignissen, die einen Zustandswechsel auslösen. Speichern Sie das Diagramm ebenfalls unter `docs/03-objektmodell/`.

Erklären Sie sich gegenseitig anhand Ihrer Quellen, welche Anforderung und welche Stelle des Anwendungsfalls in Ihren beiden Modellen sichtbar werden. Beide Diagramme einschließlich ihrer Prüfung entstehen **ohne KI-Unterstützung**. Anforderungen und Modellierungsentscheidungen außerhalb der beiden ausdrücklich freigegebenen Skill-Aufgaben bleiben Eigenleistung.

### Werkzeuge und Arbeitsstand

**Word und Miro bleiben erlaubt.** Für die KI-Analyse müssen die ausgewählten Texte als lesbarer Text vorliegen, bevorzugt als Markdown. Screenshots oder reine Bild-PDFs ersetzen diesen Text nicht. Diagramme können Sie als PDF oder Bild im Modellordner ablegen.

Sie pflegen `docs/`; der Kurs pflegt Regeln, Skills und Übungshinweise. Beim Einstieg in Übung 3 waren Commit und Push noch nicht verlangt. **Vor Übung 4 sichern Sie diese Ergebnisse mit der [Git-Teamarbeit](git-teamarbeit.md).**
