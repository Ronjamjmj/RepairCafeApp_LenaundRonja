# Integration: Diagnosetermin buchen (Release 1.0)

## 1. Ausgewählter Ablauf aus Release 1.0 (R1)

* **Kontext & Einstieg:** Der Prototyp (`SWE1/prototype_R1/index.html`) bildet den Kernprozess **„Diagnosetermin buchen“** aus Release 1.0 ab. Voraussetzung ist, dass die Anfrage bereits gestellt, durch den technischen Leiter einem Helfer zugewiesen (`F-080` / `UC-10`) und die verfügbaren Termine des Helfers hinterlegt wurden (`F-130` / `UC-09`).
* **Was macht eine Person im Browser?**
  1. Die hilfesuchende Person (`Sabine`) öffnet im Browser (`SWE1/prototype_R1/index.html`) die Terminansicht zu ihrer Reparaturanfrage.
  2. Sie sieht das Profil des zugewiesenen Helfers (`Jonas`, inkl. Fachgebiet und Bewertung) sowie eine Übersicht der freien Diagnosetermine.
  3. Sie wählt einen passenden freien Terminslot (Datum, Uhrzeit, Ort) aus und klickt auf „Termin buchen“ / „Bestätigen“.
* **Was soll daraufhin passieren?**
  1. **Paralleles Laden & Ladeanzeige (`PB-01`, `PB-02`):** Beim Öffnen der Seite werden Helferprofil und freie Zeitfenster geladen; dauert die Antwort länger als 1 Sekunde, erscheint eine Ladeanzeige (`AK-N030-2`).
  2. **Atomare Konfliktprüfung & Buchung (`PB-03`):** Die Buchungsanfrage wird an die Komponente `Terminverwaltung` (Schnittstelle `Terminvergabe`, vgl. Review `R1`) übergeben. Das System prüft unmittelbar vor dem Speichern in der In-Memory-Datenhaltung (`R2`), ob der Slot noch frei ist.
  3. **Erfolgsfall (`AK-030-1`, `PB-04 Teil 1`):** Der Termin wird verbindlich im Speicher hinterlegt, der Status der Reparaturanfrage auf *„Diagnosetermin vereinbart“* gesetzt und die Buchungsbestätigung (inkl. Datum, Uhrzeit, Ort und Helfername) innerhalb von 60 Sekunden im Browser angezeigt sowie für den Helfer vermerkt (`F-140`).
  4. **Konfliktfall (`AK-030-2`):** Wurde der Slot inzwischen von einer anderen Person gebucht, wird keine Doppelbuchung angelegt. Stattdessen meldet die Oberfläche *„Dieser Termin ist leider nicht mehr frei“* und lädt die aktualisierte Liste freier Termine neu.
  5. **Verbindungsabbruch / Timeout (`AK-030-4`, `AK-N030-2`):** Bricht die Verbindung beim Bestätigen ab oder dauert die Serverantwort länger als 15 Sekunden, bleibt die getroffene Terminauswahl erhalten, es wird kein unvollständiger Datensatz gespeichert und die Person kann über *„Erneut versuchen“* die Buchung wiederholen.

---

## 2. Zugehörige Backlog-Items, Anforderungen und Akzeptanzkriterien

### Verknüpfte Backlog-Items (Sprint 1 & Release 1.0)

* **PB-01:** Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil)
* **PB-02:** Terminübersicht erstellen und anzeigen (barrierearm nach `ReqMOB-N010` / `ReqMOB-N020`)
* **PB-03:** Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“ & Offline-Retry)
* **PB-04 (Teil 1):** Statuskopplung Reparaturanfrage („Diagnosetermin vereinbart“) & In-App-/Kalender-Bestätigung (`F-140`)

### Fachliche & nicht-funktionale Quellen

* **User Stories & Use Cases:** `US3`, `US11`, `UC-02` (Schritt 5–6), `UC-04`, `UC-05`, `UC-09`
* **Anforderungen & Feature:** `F-030` (Diagnosetermin buchen), `F-130` (Helfertermine eintragen), `F-140` (Helfer über Termin benachrichtigen), `FE-3` (Terminbuchung)
* **Qualitätsanforderungen:** `ReqMOB-N010` (Große Schrift & Kontrast), `ReqMOB-N020` (Anfrage ohne Hilfe abschließen), `ReqMOB-N030` (Antwortzeit Terminansicht), `ReqMOB-N090` (Nutzbar im Browser am Laptop), `ReqMOB-N110` (Kein Datenverlust bei Störung)
* **Architektur-Review:** `R1` (`Terminvergabe` / `Terminverwaltung`), `R2` (`Persistenz / Datenbank`), `R3` (`Anfrage-u. Geräteverwaltung` & `Rollen-u. Nutzerverwaltung`)

### Prüf- und Akzeptanzkriterien

| ID | Kriterium | Prüfnachweis / Erwartetes Verhalten |
| :--- | :--- | :--- |
| **AK-030-1** | Erfolgsfall Terminbuchung | Nach Auswahl eines freien Termins beim zugewiesenen Helfer und Bestätigung wird der Termin gespeichert und die Bestätigung erscheint innerhalb von 60 Sekunden in der App und im Kalender des Helfers (`F-140`). |
| **AK-030-2** | Fehlerfall Doppelbuchung | Bei gleichzeitigem Buchungsversuch desselben Slots erhält die zweite Person die Meldung *„Dieser Termin ist leider nicht mehr frei“* samt aktualisierter Terminliste; es entsteht keine Doppelbuchung. |
| **AK-030-3** | Alternativer Ablauf ohne Helfer | Steht kein passender Helfer zur Verfügung (`F-080`), wird ein Kontaktverweis auf Profis oder Hersteller angezeigt. |
| **AK-030-4** | Fehlerfall Verbindungsabbruch | Bei Verbindungsabbruch (z. B. Flugmodus) beim Bestätigen bleibt die Auswahl erhalten, *„Erneut versuchen“* wird angeboten und es wird kein unvollständiger Termin gespeichert. |
| **AK-N020-1 bis 4** | Usability (Zielgruppe 65+) | Mindestens 4 von 5 Testpersonen (65+) schließen die Buchung ohne Hilfe ab (max. 2 Fehlbedienungen) und können danach Datum, Uhrzeit und Ort benennen. |
| **AK-N030-1 & 2** | Antwortzeit & Ladeanzeige | Terminansicht lädt bei 200 gleichzeitigen Nutzern (4G) in ≤ 2 s (95. Perzentil); Ladeanzeige erscheint ab > 1 s Wartezeit, Hinweis *„Bitte erneut versuchen“* nach 15 s ohne Datenverlust. |
| **ReqMOB-N010 & N090** | Barrierefreiheit & Browser | Vollständig nutzbar im Browser (`index.html`, ab 1366 × 768 px) bei 200 % Schriftgröße ohne Abschneiden und mit Textkontrast ≥ 4,5:1. |

---

## 3. Beteiligte Komponenten, Typen und Tests (Anbindung an Java-Code)

* **Browser-Client (`SWE1/prototype_R1/index.html`):** Stellt Helferprofil und freie Terminslots dar, sendet die Buchungsanfrage an das Java-Backend und verarbeitet Erfolgs- sowie Konflikt-/Fehlerzustände.
* **Anwendungs- & Fachlogik (Java-Komponenten gemäß `R1`–`R3`):**
  * `Terminverwaltung` (stellt Schnittstelle `Terminvergabe` bereit): Abfragen freier Zeitfenster, atomare Verfügbarkeitsprüfung, Buchen und Sperren des Diagnosetermins.
  * `Anfrage-u. Geräteverwaltung`: Verknüpft den gebuchten Termin mit der Reparaturanfrage und aktualisiert den Status auf *„Diagnosetermin vereinbart“*.
  * `Rollen-u. Nutzerverwaltung`: Stellt Helferprofil und Fachgebiet/Bewertung bereit (`UC-04`).
  * `Persistenz / Datenbank` (In-Memory): Hält Helferdaten, Terminslots, Buchungsstatus und Reparaturanfragen für den Ablauf im Arbeitsspeicher vor.
* **Geplante Integrations- & Abnahmetests:**
  * Erfolgreiche Buchung eines freien Terminslots inkl. Statuswechsel der Reparaturanfrage (`AK-030-1`).
  * Konflikttest: Zwei parallele Buchungsanfragen auf denselben Terminslot führen genau zu einer Buchung und einmal zur Rückmeldung *„Dieser Termin ist leider nicht mehr frei“* (`AK-030-2`).
  * Resilienz- & Timeout-Test bei unterbrochener Verbindung (`AK-030-4`, `AK-N030-2`).

---

## 4. Starten der Anwendung (Lokal & In-Memory)

1. **Java-Backend starten:**
   * Projekt in IntelliJ IDEA öffnen und die Hauptklasse (`main`-Methode des HTTP-/REST-Servers im Modul `SWE1`) starten.
   * Beim Start werden initiale Testdaten (z. B. Hilfesuchende *Sabine Weber*, zugewiesener Helfer *Jonas Keller*, offene Reparaturanfrage sowie freie Diagnosetermine) automatisch **im Speicher (In-Memory)** angelegt; eine externe Datenbank ist für diesen Ablauf nicht erforderlich.
2. **Frontend im Browser öffnen:**
   * Die Datei `SWE1/prototype_R1/index.html` direkt aus IntelliJ IDEA über den integrierten Webserver (Port `63342`) im Browser öffnen (`http://localhost:63342/RepairCafeApp_LenaundRonja/SWE1/prototype_R1/index.html`).
3. **Ablauf im Browser durchspielen:**
   * In der Oberfläche die angezeigten freien Termine des zugewiesenen Helfers prüfen, einen Slot auswählen und die Buchung absenden. Die Zustandsänderung wird im Arbeitsspeicher des Backends gehalten und beim Neuladen der Terminliste direkt reflektiert.

---

## 5. Abgrenzung: Weiterhin simulierte Schritte im Prototyp

Da der Fokus von Release 1.0 auf dem Kernablauf **„Diagnosetermin buchen“** liegt, werden folgende vor- und nachgelagerte Schritte im aktuellen Prototyp noch simuliert bzw. über vordefinierte In-Memory-Daten abgebildet:

| Bereich / Schritt | Aktuelle Umsetzung im Prototyp (Simulation / Stub) | Geplante Ablösung (Backlog / Release) |
| :--- | :--- | :--- |
| **Persistente Datenbank (`R2`)** | Alle Entitäten (Anfragen, Helfer, Termine) liegen ausschließlich **im Arbeitsspeicher (In-Memory)** und werden beim Neustart des Backends zurückgesetzt. | Ablösung durch dauerhafte Persistenzschicht in späteren Ausbaustufen. |
| **Authentifizierung & Registrierung (`F-010`, `UC-01`)** | Kein echter Login; die Session von *Sabine Weber* und die zugehörige Reparaturanfrage sind fest vorausgewählt. | **PB-04 (Teil 2)** in Release 1.1 (Anmeldung & Kontaktabfrage). |
| **Anfragenstellung & Helferzuweisung (`F-020`, `F-080`, `UC-10`)** | Die offene Reparaturanfrage sowie die Zuweisung zu Helfer *Jonas Keller* durch den technischen Leiter (*Martin*) sind als initiale Testdaten vorbelegt. | Vorgelagerte Features (`FE-2`, `FE-5`). |
| **Pflege der Helfertermine (`F-130`, `UC-09`)** | Die freien Zeitfenster des Helfers werden beim Start als statische In-Memory-Slots initialisiert, statt über eine Admin-Maske der Mitgründerin (*Rosa*) eingetragen zu werden. | Verwaltungsansicht (`FE-3` / `FE-7`). |
| **Externe Benachrichtigungen (`F-100`, `F-140`, `UC-07`)** | Der Versand von E-Mail- oder SMS-Bestätigungen bzw. Kalender-Syncs an externe Dienste erfolgt nicht real, sondern wird nur im Backend-Log / als UI-Status bestätigt. | **PB-04 (Teil 1)** für echte In-App-Statuskopplung; externe Kanäle in späteren Releases. |
| **Diagnose, Ersatzteilempfehlung & Reparaturtermin (`F-040`–`F-060`)** | Nachgelagerte Schritte nach dem Diagnosetermin sind im R1-Prototyp noch nicht ausführbar. | **PB-04 (Teil 2)** in Release 1.1. |

---

## 6. Test- und Abnahmenotiz zu Release 1.0 (Stand: Prototyp-Prüfung)

| Prüfbereich | Bezug | Gemessenes Ergebnis | Bewertung / Offener Punkt |
| :--- | :--- | :--- | :--- |
| **Lokale Seitenlade-Simulation** | `PB-01`, `ReqMOB-N030`, `AK-N030-1` | **151 / 200** Anfragen erfolgreich, **49** endeten mit `ECONNRESET` (24,5 % Abbruchquote); **p95 = 231 ms** für erfolgreiche Aufrufe. | **Nicht erfüllt / Nacharbeit nötig:** Kein echter 4G-Lasttest durchgeführt. Die 49 `ECONNRESET`-Abbrüche unter lokaler Last müssen untersucht werden. |
| **Farbkontrast (Sternfarbe)** | `PB-02`, `ReqMOB-N010` | Gemessenes Kontrastverhältnis der Sternfarbe: **4,38:1**. | **Knapp verfehlt:** Zielwert ist **≥ 4,5:1** (WCAG 2.1 AA). Sternfarbe abdunkeln. |
| **Schriftskalierung (200 %)** | `PB-02`, `ReqMOB-N010` | **Nicht durchgeführt.** | **Offen:** Manuelle Prüfung auf Überlappung/Abschneiden steht noch aus. |
| **Usability-Test (Zielgruppe 65+)** | `PB-02`, `ReqMOB-N020`, `AK-N020-1` bis `4` | **Nicht durchgeführt.** | **Offen:** Test mit 5 Personen (65+) steht noch aus. |

*Hinweis: Die Bewertung, Priorisierung und Einplanung dieser offenen Punkte für kommende Sprints erfolgt im Team in `releaseplanung.md` und `sprint-backlog.md`.*
```[cite: 10]
