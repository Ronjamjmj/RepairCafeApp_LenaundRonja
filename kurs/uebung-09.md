Software Engineering 1 · Wintersemester 2026/2027

# Übungsblatt 9 – Release, Semesterabschluss und Zielarchitektur

Prof. Dr. Sebastian Dünnebeil, Hochschule München

Stellen Sie Ihr erstes Release fertig, fassen Sie die Ergebnisse des Semesters zusammen und entwerfen Sie eine Zielarchitektur für die Weiterentwicklung Ihrer Anwendung.

## Vorbereitung

Öffnen Sie Ihr Team-Repository in IntelliJ, übernehmen Sie die Lehrvorlage und arbeiten Sie abwechselnd auf `main`. [Git-Teamarbeit](git-teamarbeit.md#ab-übung-8-gemeinsam-auf-main)

## Aufgabe 1 – Setzen Sie Release R1 um und testen Sie es

1. Prüfen Sie anhand Ihres Release-Plans aus Übung 7, welche Funktionen von `R1` noch fehlen. Passen Sie den Umfang bei Bedarf begründet an. Halten Sie fest, welche Backlog-Items Sie auf ein späteres Release verschieben.
2. Vervollständigen Sie `R1` mit GitHub Copilot. Entwickeln Sie Ihre bestehende Java-Anwendung und die Browser-Oberfläche aus Übung 8 schrittweise weiter. Verwenden Sie Ihre eigenen Anforderungen und Akzeptanzkriterien. Setzen Sie jeweils ein Backlog-Item um und prüfen Sie das Ergebnis, bevor Sie weiterarbeiten.

   Beispiel-Prompt (ergänzen Sie Ihre Angaben):

   ```text
   Setze [Backlog-Item] anhand unserer Akzeptanzkriterien [Kriterien] um.
   Nutze unseren vorhandenen Code und die bestehenden Schnittstellen.
   Ändere nur src/ und prototype/. Erhalte die bisherigen Funktionen und Tests.
   Verwende keine neuen Frameworks. Frage bei fehlenden Angaben nach.
   ```

3. Starten Sie Ihre Anwendung [lokal](technik/uebung-08/README.md). Prüfen Sie die vereinbarten Funktionen von `R1` selbst anhand Ihrer Akzeptanzkriterien. Dokumentieren Sie das tatsächliche Ergebnis, auch wenn Kriterien nicht erfüllt oder noch nicht geprüft sind.

   | Akzeptanzkriterium | Erwartetes Ergebnis | Beobachtetes Ergebnis | Status |
   | --- | --- | --- | --- |
   | ... | ... | ... | erfüllt / nicht erfüllt / nicht geprüft |

   Zusätzliche Unit- oder automatisierte Integrationstests sind nicht erforderlich.
4. Bereiten Sie eine kurze Demonstration für den Lehrenden als Stakeholder vor. Zeigen Sie, welchen Nutzen Ihre Software bietet und welche Abläufe tatsächlich funktionieren.

Copilot ist für die Umsetzung unter `src/` und `prototype/` erlaubt. Die Auswahl der Funktionen, Anforderungen, Akzeptanzkriterien und ihre fachliche Prüfung liegen beim Team. Das Soll-Aktivitätsdiagramm aus Übung 6 bleibt außerhalb des KI-Kontexts.

## Aufgabe 2 – Fassen Sie Ihre Ergebnisse zusammen

Erstellen Sie ein gemeinsames Abschlussdokument zu den Übungen 1 bis 9. Gehen Sie von Ihrer Software aus und erläutern Sie, wie diese entstanden ist:

- **Produktidee und Anforderungen:** Welches Problem lösen Sie für welche Nutzer? Welche Anforderungen setzt Ihr Prototyp um?
- **Modellierung:** Wie haben Ihnen die Objekt-, Zustands-, Klassen-, Komponenten- und Aktivitätsdiagramme beim Entwurf geholfen?
- **Agile Planung:** Warum haben Sie diese Funktionen für `R1` ausgewählt?
- **Implementierung und Tests:** Was haben Sie umgesetzt und welche Akzeptanzkriterien sind erfüllt? Welche Funktionen fehlen oder werden nur simuliert?

Wählen Sie aussagekräftige Beispiele und Abbildungen aus Ihren bisherigen Ergebnissen aus. Verlinken Sie die vollständigen Artefakte im Team-Repository. Verfolgen Sie einen konkreten Ablauf Ihrer Anwendung von der Anforderung über die Modelle bis zur Implementierung und zum Akzeptanztest. Erläutern Sie gegebenenfalls Abweichungen zwischen Planung, Modellen und Software.

## Aufgabe 3 – Entwerfen Sie eine Zielarchitektur (ohne KI)

Stellen Sie sich vor, dass Sie Ihre Anwendung zukünftig vielen Nutzern auf unterschiedlichen Geräten zur Verfügung stellen wollen.

1. Zeichnen Sie eine Zielarchitektur auf Basis Ihrer bisherigen Architektur. Stellen Sie die Clients, das Backend mit seinen fachlichen Komponenten, die Datenhaltung und gegebenenfalls externe Dienste dar. Kennzeichnen Sie die Schnittstellen.
2. Überlegen Sie, wo und wie Sie die einzelnen Teile betreiben wollen (Deployment). Welche Teile laufen gemeinsam, welche getrennt? Wie greifen die Clients über das Internet auf die Anwendung zu? Wo werden Daten dauerhaft gespeichert?
3. Begründen Sie eine Architekturentscheidung anhand einer Qualitätsanforderung, zum Beispiel Änderbarkeit oder Skalierbarkeit. Nennen Sie einen nächsten Entwicklungsschritt.

Fügen Sie die Zielarchitektur und Ihre Begründung in das Abschlussdokument ein. Eine Implementierung der Zielarchitektur ist nicht erforderlich.

## Abgabe

Sichern Sie die Anwendung und das Abschlussdokument einschließlich der Akzeptanztestergebnisse und Zielarchitektur auf `main` in Ihrem Team-Repository. Stellen Sie sicher, dass die Lehrperson Zugriff hat. Laden Sie das konsolidierte Dokument gemäß den Angaben in der Vorlesung auf Moodle hoch. Beide Teammitglieder sollen die Ergebnisse selbst erklären können.

## Bonus – Bringen Sie Ihre Anwendung in die Cloud (freiwillig)

Informieren Sie sich über Docker und versuchen Sie mithilfe von KI, Ihre Anwendung als Container in der Cloud bereitzustellen. Mögliche Plattformen sind [Render](https://render.com/docs/docker) und [Azure Container Apps](https://learn.microsoft.com/de-de/azure/container-apps/get-started-existing-container-image-portal).

Experimentieren Sie in einer separaten Kopie, ohne das Team-Repository zu verändern. Der bisherige Server ist nur für den lokalen Betrieb vorgesehen. Lassen Sie sich die nötigen Anpassungen und Sicherheitsaspekte erklären. Verwenden Sie ausschließlich fiktive Daten, veröffentlichen Sie keine privaten Repositorys oder Zugangsdaten und nutzen Sie nur kostenfreie Angebote. Löschen Sie nicht mehr benötigte Cloud-Ressourcen.

Auch wenn das Deployment nicht gelingt, ist das eine Gelegenheit, Neues zu lernen. Die Bonusaufgabe ist nicht Voraussetzung für den Schein.
