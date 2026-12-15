# Vergleichs- und Implementierungsprotokoll: Diagnosetermin buchen

## 1. Ausgangslage und Vergleichsgegenstand
* **Ist-Ablauf (PlantUML-Aktivitätsdiagramme):** Ist eine Visulaisierung des Codesneigt den aktuellen technischen Ablauf rund um `Terminverwaltung`, Terminprüfung auf fehlende Werte (`Terminwert fehlt?`), Duplikatprüfung (`Helfer-Referenz und Zeitpunkt gleich?`), Suche nach freien Terminen (`Alle Termine durchlaufen`, `Termin frei und Helfer-Referenz identisch?`) sowie Buchungsversuche inklusive Meldungen  (`Konfliktmeldung ausgeben`, `Bestaetigung ausgeben`) und Testabbrüchen.
* **Soll-Ablauf (Pin-Notation):** Ist nur ein Modell (unabhängig vom Code) eigt den Ablauf mit klaren Ein- und Ausgangspins an Aktivitäten und Objekten:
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
* **Test-/Konsolensimulation:**  Der Ist-Ablauf enthält Testschritte (`Zweite Testanfrage mit Helfer erzeugen`, `Testabbruch: ...`) und reine Konsolensimulationen (`Keine echte Bestaetigung per UI oder Benachrichtigung implementiert.`).
* **Rücksprung bei belegtem Termin:** Im Soll-Ablauf führt `[Termin vergeben]` über `Meldung „Termin vergeben“ anzeigen` direkt zurück an den Einstieg vor `Terminauswahl öffnen`. Im Ist-Ablauf wird bei Konflikten/nicht mehr freien Slots teils neu abgefragt oder der Test abgebrochen, ohne einen durchgängigen UI-Auswahldialog zurückzusetzen.

### 2.2 Zustände 
* ** Zustände im Ist-Ablauf:** Prüfungen wie `Terminwert fehlt?`, `Kein Helfer gesetzt?`, `Duplikat gefunden?` oder `Termin bereits gebucht?` sind im Ist-Ablauf verstreut über verschiedene Abschnitte verteilt, statt sauber an den Übergang zwischen Auswahl (`Termin auswählen`) und Buchung (`Diagnosetermin buchen`) gebündelt zu sein.

### 2.3 Rückgabewerte, Fehler und Bestätigung
* **Status- und Fehlercodes im Ist-Ablauf:** Es existieren Rückgaben wie `TERMIN_NICHT_VERFUEGBAR`, `TERMIN_NICHT_MEHR_FREI` und `ERFOLGREICH` sowie fachliche Fehlermeldungen (`Terminwert fehlt`, `Der Anfrage ist noch kein Helfer zugewiesen`, `Termin ist bereits eingetragen`).
* **Fehlende Bestätigung im Ist-Ablauf:** Bestätigung über Benachrichtigung ist im Ist-Diagramm ausdrücklich nicht umgesetzt; im Soll-Ablauf ist `Bestätigung anzeigen` nach `Diagnosetermin buchen` fester Bestandteil des Abschlusses.

---

## 3. Implementierungsprotokoll (Soll-Umsetzung)

| Arbeitspaket | Release-Feature | Ziel im Soll-Ablauf | Konkrete Umsetzungsschritte | Release | Priorität | Status | Verantwortlich |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **AP-1: Auswahl & paralleles Laden** | Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil) | `Terminauswahl öffnen` -> `Freie Termine abrufen` + `Helferprofil abrufen` | Einstiegspunkt für die Terminauswahl schaffen; freie Termine und Helferprofil parallel laden und auf fehlende Anfrage/fehlenden Helfer validieren. | Release 1.0 | Hoch | In Arbeit | Backend / Frontend |
| **AP-2: Übersicht aufbauen & anzeigen** | Terminübersicht erstellen und anzeigen | `Terminübersicht erstellen` -> `Terminübersicht anzeigen` | Geladene Pins (`Freie Termine`, `Helferprofil`) zu einer Terminübersicht zusammenführen und in der Oberfläche darstellen. | Release 1.0 | Hoch | In Arbeit | Frontend |
| **AP-3: Konfliktprüfung & Buchung** | Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“) | `Termin auswählen` -> `[Termin vergeben]` / `[Termin frei]` -> `Diagnosetermin buchen` | Vor dem Speichern atomar prüfen, ob der gewählte Slot noch frei ist. Bei Belegung `Meldung „Termin vergeben“ anzeigen` und zurück zur Auswahl führen; sonst buchen. | Release 1.0 | Hoch | Offen | Backend |
| **AP-4: Kopplung & Bestätigung** | Statuskopplung Reparaturanfrage (Diagnosetermin vereinbart); Echte UI- und Benachrichtigungsbestätigung (statt Konsolensimulation) | `Reparaturanfrage [Diagnosetermin vereinbart]` -> `Bestätigung anzeigen` | Status der Reparaturanfrage auf `Diagnosetermin vereinbart` aktualisieren und echte UI-/Benachrichtigungsbestätigung anstelle der Konsolensimulation ausgeben. | Release 1.0 / 1.1 | Mittel / Hoch | Offen | Backend / Frontend |
| **AP-5: Test- und Diagrammbereinigung** | Bereinigung Testschritte und Angleichung PlantUML-Soll-Diagramm | Saubere Trennung von Fachlogik und Tests | Test-spezifische Schritte (`Testabbruch`, zweite Testanfrage) aus dem Produktiv-Ablauf trennen und das PlantUML-Diagramm auf den Soll-Stand angleichen. | Release 1.1 | Mittel | Offen | QA / Architektur |

---

## 4. Offene Klärungspunkte vor der Umsetzung
1. **Zuständigkeit der Konfliktprüfung:** Soll die Prüfung `[Termin frei]` vs. `[Termin vergeben]` erst beim Klick auf buchen (`Diagnosetermin buchen`) oder bereits beim Öffnen/Aktualisieren der Übersicht greifen?
2. **Art der Bestätigung:** Welche konkrete Ausgabe wird für `Bestätigung anzeigen` erwartet (UI-Ansicht, E-Mail/Push-Benachrichtigung oder beides)?
3. **Verhältnis zum Ist-Diagramm:** Sollen die bestehenden PlantUML-Diagramme durch ein aktualisiertes Soll-Diagramm ersetzt oder als getrennte Ist-/Soll-Artefakte gepflegt werden?