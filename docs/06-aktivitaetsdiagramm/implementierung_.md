# Vergleichs- und Implementierungsprotokoll: Diagnosetermin buchen

## 1. Ausgangslage und Vergleichsgegenstand
* **Ist-Ablauf (PlantUML-Aktivitätsdiagramme):** Zeigt den aktuellen technischen bzw. testgetriebenen Ablauf rund um `Terminverwaltung`, Terminprüfung auf fehlende Werte (`Terminwert fehlt?`), Duplikatprüfung (`Helfer-Referenz und Zeitpunkt gleich?`), Suche nach freien Terminen (`Alle Termine durchlaufen`, `Termin frei und Helfer-Referenz identisch?`) sowie Buchungsversuche inklusive Konsolenausgaben (`Konfliktmeldung ausgeben (Konsolensimulation)`, `Bestaetigung ausgeben (Konsolensimulation)`) und Testabbrüchen (`Testabbruch: ...`).
* **Soll-Ablauf (Pin-Notation):** Zeigt den fachlichen Zielablauf mit klaren Ein- und Ausgangspins an Aktivitäten und Objekten:
  1. `Terminauswahl öffnen`
  2. Paralleler Abruf (`Fork` / `Join`) von `Freie Termine abrufen` (Pin: `Freie Termine`) und `Helferprofil abrufen` (Pin: `Helferprofil`)
  3. `Terminübersicht erstellen` (Pin: `Terminübersicht`) -> `Terminübersicht anzeigen`
  4. `Termin auswählen` -> Entscheidung `[Termin vergeben]` vs. `[Termin frei]`
  5. Bei `[Termin vergeben]`: `Meldung „Termin vergeben“ anzeigen` und Rücksprung vor `Terminauswahl öffnen`
  6. Bei `[Termin frei]`: `Diagnosetermin buchen` -> Übergang an `Reparaturanfrage [Diagnosetermin vereinbart]` -> `Bestätigung anzeigen` -> Endknoten

---

## 2. Zentrale Abweichungen (Ist vs. Soll)

### 2.1 Prozessstruktur und Reihenfolge
* **Parallele Datenbeschaffung vs. sequenzielle Suche:** Der Soll-Ablauf holt freie Termine und Helferprofil parallel (`Freie Termine abrufen` und `Helferprofil abrufen`) und führt sie in `Terminübersicht erstellen` zusammen. Im Ist-Ablauf dominieren sequenzielle Prüf- und Schleifenlogiken über bestehende Einträge und Termine.
* **UI-/Benutzerfluss vs. Test-/Konsolensimulation:** Der Soll-Ablauf bildet einen interaktiven Auswahl- und Buchungsfluss (`Terminauswahl öffnen`, `Terminübersicht anzeigen`, `Termin auswählen`, `Bestätigung anzeigen`) ab. Der Ist-Ablauf enthält Testschritte (`Zweite Testanfrage mit Helfer erzeugen`, `Testabbruch: ...`) und reine Konsolensimulationen (`Keine echte Bestaetigung per UI oder Benachrichtigung implementiert.`).
* **Rücksprung bei belegtem Termin:** Im Soll-Ablauf führt `[Termin vergeben]` über `Meldung „Termin vergeben“ anzeigen` direkt zurück an den Einstieg vor `Terminauswahl öffnen`. Im Ist-Ablauf wird bei Konflikten/nicht mehr freien Slots teils neu abgefragt oder der Test abgebrochen, ohne einen durchgängigen UI-Auswahldialog zurückzusetzen.

### 2.2 Daten- und Pin-Schnittstellen
* **Explizite Pins im Soll-Ablauf:** `Freie Termine`, `Helferprofil`, `Terminübersicht` sowie der Anschluss an `Reparaturanfrage [Diagnosetermin vereinbart]` sind als Daten-/Objektflüsse sichtbar.
* **Implizite Zustände im Ist-Ablauf:** Prüfungen wie `Terminwert fehlt?`, `Kein Helfer gesetzt?`, `Duplikat gefunden?` oder `Termin bereits gebucht?` sind im Ist-Ablauf verstreut über verschiedene Abschnitte verteilt, statt sauber an den Übergang zwischen Auswahl (`Termin auswählen`) und Buchung (`Diagnosetermin buchen`) gebündelt zu sein.

### 2.3 Rückgabewerte, Fehler und Bestätigung
* **Status- und Fehlercodes im Ist-Ablauf:** Es existieren Rückgaben wie `TERMIN_NICHT_VERFUEGBAR`, `TERMIN_NICHT_MEHR_FREI` und `ERFOLGREICH` sowie fachliche Fehlermeldungen (`Terminwert fehlt`, `Der Anfrage ist noch kein Helfer zugewiesen`, `Termin ist bereits eingetragen`).
* **Fehlende echte Bestätigung im Ist-Ablauf:** Eine reale Bestätigung über UI oder Benachrichtigung ist laut Notiz im Ist-Diagramm ausdrücklich nicht umgesetzt; im Soll-Ablauf ist `Bestätigung anzeigen` nach `Diagnosetermin buchen` fester Bestandteil des Abschlusses.

---

## 3. Implementierungsprotokoll (Soll-Umsetzung)

| Arbeitspaket | Ziel im Soll-Ablauf | Konkrete Umsetzungsschritte | Status / Hinweis |
| :--- | :--- | :--- | :--- |
| **AP-1: Auswahl & paralleles Laden** | `Terminauswahl öffnen` -> `Freie Termine abrufen` + `Helferprofil abrufen` | Einstiegspunkt für die Terminauswahl schaffen; freie Termine und Helferprofil parallel laden und auf fehlende Anfrage/fehlenden Helfer validieren. | Offen |
| **AP-2: Übersicht aufbauen & anzeigen** | `Terminübersicht erstellen` -> `Terminübersicht anzeigen` | Geladene Pins (`Freie Termine`, `Helferprofil`) zu einer Terminübersicht zusammenführen und in der Oberfläche darstellen. | Offen |
| **AP-3: Konfliktprüfung & Buchung** | `Termin auswählen` -> `[Termin vergeben]` / `[Termin frei]` -> `Diagnosetermin buchen` | Vor dem Speichern atomar prüfen, ob der gewählte Slot noch frei ist. Bei Belegung `Meldung „Termin vergeben“ anzeigen` und zurück zur Auswahl führen; sonst buchen. | Offen |
| **AP-4: Kopplung & Bestätigung** | `Reparaturanfrage [Diagnosetermin vereinbart]` -> `Bestätigung anzeigen` | Status der Reparaturanfrage auf `Diagnosetermin vereinbart` aktualisieren und echte UI-/Benachrichtigungsbestätigung anstelle der Konsolensimulation ausgeben. | Offen |
| **AP-5: Test- und Diagrammbereinigung** | Saubere Trennung von Fachlogik und Tests | Test-spezifische Schritte (`Testabbruch`, zweite Testanfrage) aus dem Produktiv-Ablauf trennen und das PlantUML-Diagramm auf den Soll-Stand angleichen. | Offen |

---

## 4. Offene Klärungspunkte vor der Umsetzung
1. **Zuständigkeit der Konfliktprüfung:** Soll die Prüfung `[Termin frei]` vs. `[Termin vergeben]` erst beim Klick auf buchen (`Diagnosetermin buchen`) oder bereits beim Öffnen/Aktualisieren der Übersicht greifen?
2. **Art der Bestätigung:** Welche konkrete Ausgabe wird für `Bestätigung anzeigen` erwartet (UI-Ansicht, E-Mail/Push-Benachrichtigung oder beides)?
3. **Verhältnis zum Ist-Diagramm:** Sollen die bestehenden PlantUML-Diagramme durch ein aktualisiertes Soll-Diagramm ersetzt oder als getrennte Ist-/Soll-Artefakte gepflegt werden?