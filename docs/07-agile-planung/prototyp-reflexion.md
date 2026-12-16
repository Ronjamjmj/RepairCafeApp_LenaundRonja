# Verbesserungsvorschläge für den Prototypen (`SWE1/prototype_R1/index.html`)

Basierend auf den Anforderungen (`anforderungen.md`), den Personas (`personas.md`), dem Reviewprotokoll (`reviewprotokoll.md`) und dem Backlog (`productbacklog.md`) sollten am Prototypen für Release 1.0 und Release 1.1 folgende konkrete Anpassungen umgesetzt werden:

---

## 1. Barrierefreiheit & Usability (Zielgruppe 65+, Persona Sabine)

* **Schriftgröße & Kontrast (`ReqMOB-N010`):**
  * Umschalter oder responsive CSS-Skalierung (relative Einheiten wie `rem`/`em` statt fester `px`), sodass alle Elemente bei **200 % Systemschriftgröße** ohne Überlappung oder Abschneiden lesbar bleiben.
  * Kontrastverhältnis von Text und Buttons auf mindestens **4,5:1 (WCAG 2.1 AA)** anheben.
* **Eindeutige Termin- und Ortsinformationen (`AK-020-4`, `Szenario Sabine`):**
  * Auf der Übersichts- und Bestätigungsseite neben Datum und Uhrzeit auch den **konkreten Veranstaltungsort** (z. B. *Stadtteiltreff*) sowie den **Namen, das Fachgebiet und die Sternebewertung des zugewiesenen Helfers** (`UC-04`) prominent anzeigen, damit ältere Nutzer alle Angaben ohne Nachfragen erfassen.
* **Fehlertolerante Bedienung (`AK-020-3`):**
  * Große Klickflächen für Terminslots und Buttons sowie eine klare Zurück-/Ändern-Möglichkeit vor der endgültigen Buchung, um Fehlbedienungen (max. 2 pro Person) zu vermeiden.

---

## 2. Fehlerbehandlung, Ladezustände & Konfliktschutz

* **Ladeanzeige & Timeout (`AK-N030-2`, `PB-01`):**
  * Beim parallelen Laden von Helferprofil und freien Terminen eine sichtbare **Ladeanzeige ab > 1 Sekunde** Wartezeit einblenden.
  * Nach **15 Sekunden ohne Serverantwort** eine verständliche Meldung (*„Bitte erneut versuchen“*) anzeigen, ohne dass bereits gewählte Eingaben verloren gehen.
* **Konfliktrücksprung bei Doppelbuchung (`AK-030-2`, `PB-03`):**
  * Falls ein gewählter Slot zwischen Auswahl und Bestätigung von einer anderen Person gebucht wurde, darf keine stille Überschreibung oder Konsolenmeldung erfolgen. Stattdessen erscheint direkt im Browser der Hinweis *„Dieser Termin ist leider nicht mehr frei“* und die Liste der freien Termine lädt automatisch neu.
* **Verbindungsabbruch / Offline-Verhalten (`AK-030-4`):**
  * Bei Verbindungsabbruch während der Buchung bleibt der ausgewählte Slot im Client-State gespeichert und der Button **„Erneut versuchen“** wird angeboten.
* **Alternativer Ablauf ohne verfügbaren Helfer / Termin (`AK-030-3`, `UC-02` Ausnahme `5e`/`6e`):**
  * Falls kein passender Helfer zugewiesen werden konnte, zeigt die Oberfläche einen **Kontaktverweis auf Profis oder Hersteller** an; falls aktuell keine freien Slots vorliegen, erscheint ein klarer Hinweis statt einer leeren Liste.

---

## 3. Architektur, Integration & Bereinigung (Release 1.0 → 1.1)

* **Konsolensimulation durch echte UI- und Backend-Anbindung ersetzen (`PB-04 Teil 1`, `R1`–`R3`):**
  * Alle simulierten Konsolenausgaben entfernen und die Oberfläche über echte HTTP-Schnittstellen an die Java-Komponenten anbinden:
    * `Terminverwaltung` (`Terminvergabe`, `R1`) für freie Slots und atomare Buchung inkl. Locking.
    * `Anfrage-u. Geräteverwaltung` (`R3`) für den Statuswechsel der Reparaturanfrage auf *„Diagnosetermin vereinbart“*.
    * `Rollen-u. Nutzerverwaltung` (`R3`) für Helferprofil und Fachgebiet.
* **Datenschutz im Frontend absichern (`ReqMOB-N050`):**
  * Sicherstellen, dass in der Browser-Ansicht und den API-Antworten keine sensiblen Kontaktdaten (z. B. Telefonnummern) für unberechtigte Rollen ausgeliefert werden.
* **Testschritte aus dem Produktivablauf kapseln (`PB-05`):**
  * Test-spezifische Hilfsbuttons oder Abbruch-Simulationen aus dem regulären Nutzerpfad von `index.html` trennen und das PlantUML-Soll-Diagramm an den bereinigten Ablauf angleichen.
* **Vorbereitung für Release 1.1 (`PB-04 Teil 2`):**
  * UI-Komponenten modular strukturieren, sodass in Release 1.1 die **Kurzregistrierung/Kontaktabfrage** (`F-010`, `AK-010-1` bis `4`), die **Anzeige der Ersatzteilempfehlung** (`F-050`) sowie die **Buchung eines Reparaturtermins** (`F-060`) nahtlos ergänzt werden können.

---

## Priorisierte Umsetzungsübersicht

| Priorität | Maßnahme | Betrifft | Bezug (Anforderung / Backlog) |
| :--- | :--- | :--- | :--- |
| **Hoch** | Echte Buchungsbestätigung & Statuswechsel in UI statt Konsolensimulation | Frontend / Backend | `PB-04 (Teil 1)`, `AK-030-1`, `F-140` |
| **Hoch** | Konfliktrücksprung (*„Dieser Termin ist leider nicht mehr frei“*) & Neuladen | Frontend / Backend | `PB-03`, `AK-030-2`, `R1` |
| **Hoch** | 200 % Schriftskalierung, Kontrast ≥ 4,5:1 & vollständige Termin-/Ortsanzeige | Frontend (CSS/HTML) | `PB-02`, `ReqMOB-N010`, `AK-020-4` |
| **Mittel** | Ladeanzeige (> 1 s), Timeout (15 s) & Offline-Retry (*„Erneut versuchen“*) | Frontend | `PB-01`, `PB-03`, `AK-N030-2`, `AK-030-4` |
| **Mittel** | Bereinigung von Testschritten & Vorbereitung für Release-1.1-Masken | Frontend / QA | `PB-05`, `PB-04 (Teil 2)` |
