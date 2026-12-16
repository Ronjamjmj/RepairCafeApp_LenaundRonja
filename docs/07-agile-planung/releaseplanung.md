# Releaseplanung: Diagnosetermin buchen (Repair-Café-App)

## 1. Zeitplan

| Titel | Start | Ende | Typ | Bezug zu Sprint / Planung |
| :--- | :--- | :--- | :--- | :--- |
| Sprint 1: Kernablauf Diagnosetermin (PB-01 bis PB-03) | 2027-01-11 | 2027-01-29 | Sprint | Sprint 1 (16 Story Points) – Auswahl, Übersicht & konfliktfreie Buchung |
| Release 1.0: Restliche Entwicklung & Integration (PB-04 Teil 1) | 2027-02-01 | 2027-03-05 | Phase | Statuskopplung & In-App-/Kalender-Bestätigung (ohne Konsolensimulation) |
| Release 1.0: Test, Barrierefreiheits- & Usability-Abnahme | 2027-03-08 | 2027-03-26 | Phase | Prüfung gemäß DoD (200 % Schrift, Testgruppe 65+, Lasttest 200 Nutzer) |
| Go-live 1.0 | 2027-04-01 | 2027-04-01 | Meilenstein | Produktivstart Kernprozess Diagnosetermin |
| Release 1.1: Entwicklung & Modell-Bereinigung (PB-04 Teil 2 / PB-05) | 2027-04-05 | 2027-05-28 | Phase | Anmeldung & Kontaktabfrage, Ersatzteilempfehlung, Reparaturtermin buchen, Testbereinigung & PlantUML-Soll |
| Go-live 1.1 | 2027-06-15 | 2027-06-15 | Meilenstein | Produktivstart Folgeprozess & bereinigtes Soll-Modell |

---

## 2. Release-Scope (verknüpft mit Product & Sprint Backlog)

| Item-ID | Feature / Arbeitspaket | Release | Sprint-Zuordnung | Story Points | Priorität | Status | Verantwortlich |
| :--- | :--- | :--- | :--- | :---: | :--- | :--- | :--- |
| **PB-01** | Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil inkl. Bewertung) | Release 1.0 | Sprint 1 | 5 | Hoch | In Arbeit | Backend / Frontend |
| **PB-02** | Terminübersicht erstellen und anzeigen (barrierearm nach ReqMOB-N010 / N020) | Release 1.0 | Sprint 1 | 3 | Hoch | In Arbeit | Frontend |
| **PB-03** | Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“ & Offline-Retry) | Release 1.0 | Sprint 1 | 8 | Hoch | Offen | Backend / Frontend |
| **PB-04 (Teil 1)** | Statuskopplung Reparaturanfrage („Diagnosetermin vereinbart“) & In-App-/Kalender-Bestätigung (`F-140`, `AK-030-1`) | Release 1.0 | Nach Sprint 1 | 3 | Hoch | Offen | Backend / Frontend |
| **PB-04 (Teil 2)** | Anmeldung & Kontaktabfrage (`F-010`, `US1`, `UC-01`), Ersatzteilempfehlung erfassen/einsehen (`F-040`, `F-050`, `US4`, `US6`, `UC-08`) sowie Reparaturtermin buchen (`F-060`, `US4`, `UC-06`) | Release 1.1 | Release 1.1 | 5 | Hoch | Offen | Backend / Frontend |
| **PB-05** | Bereinigung Testschritte (Entfernung Konsolensimulation) und Angleichung PlantUML-Soll-Diagramm (`R1`–`R3`) | Release 1.1 | Release 1.1 | 3 | Mittel | Offen | QA / Architektur |

---

## 3. Qualitätssicherung & Abnahmekriterien (aus Definition of Done)

Jedes Release-Inkrement wird vor dem Go-live verbindlich gegen die **Definition of Done (DoD)** geprüft:

* **Repository & Integration:** Quellcode ist im Team-Repository gemerged und ohne Konsolensimulation in Frontend, Backend und gemeinsame Persistenz/Datenbank (`R2`) integriert.
* **Funktionale Akzeptanzkriterien (`AK-010-*`, `AK-030-*`):**
  * **Release 1.0:** Buchungsbestätigung < 60 s, Konfliktmeldung bei vergebenem Termin (`AK-030-2`), Erhalt der Auswahl bei Verbindungsabbruch (`AK-030-4`) sowie Kontaktverweis ohne passenden Helfer (`AK-030-3`).
  * **Release 1.1:** Kurzregistrierung/-anmeldung mit Name und Telefonnummer und/oder E-Mail inklusive Validierung und Dublettenprüfung (`AK-010-1` bis `4`), Nachweis von Ersatzteilempfehlung (optional mit Richtpreis) und Buchung eines Reparaturtermins beim selben Helfer nach Markieren von „Ersatzteil vorhanden“ (`F-040`, `F-050`, `F-060`).
* **Nicht-funktionale Qualitätsziele:**
  * **Performance (`ReqMOB-N030`):** Terminansicht lädt bei 200 gleichzeitigen Nutzern (4G) in ≤ 2 s (95. Perzentil); Ladeanzeige ab > 1 s (`AK-N030-2`).
  * **Barrierefreiheit & Usability (`ReqMOB-N010`, `ReqMOB-N020`):** Lesbar bei 200 % Schriftgröße (Kontrast ≥ 4,5:1); ≥ 4 von 5 Testpersonen (65+) schließen die Buchung ohne Hilfe ab (`AK-N020-1` bis `4`).
  * **Datenschutz & Testabdeckung (`ReqMOB-N040`, `ReqMOB-N050`, `ReqMOB-N080`):** EU-Datenhaltung, rollenbasierter Schutz der Telefonnummer und ≥ 80 % Backend-Testabdeckung.

---

## 4. Risiken und Abhängigkeiten

### Risiken

| Risiko | Betrifft | Auswirkung | Maßnahme | Verantwortlich |
| :--- | :--- | :--- | :--- | :--- |
| **Race Condition bei gleichzeitiger Buchung** (`AK-030-2`) | PB-03 (Sprint 1) & PB-04 Teil 2 (Release 1.1) | Hoch | Atomares Locking/Verfügbarkeitsprüfung in `Terminverwaltung` (`R1`) für Diagnose- und Reparaturtermine; Rücksprung mit Meldung „Dieser Termin ist leider nicht mehr frei“ und Neuladen der Liste. | Backend |
| **Uneinheitliche Pflichtfelder bei Anmeldung & Kontaktabfrage** (`US1` Pflicht-Telefonnummer vs. `F-010` Telefonnummer und/oder E-Mail) | PB-04 Teil 2 (Release 1.1) | Mittel | Verbindliche Festlegung der Kontaktfeld-Validierung (`AK-010-1` bis `4`) und rollenbasierte Sichtbarkeit der Kontaktdaten (`ReqMOB-N050`) vor Start von Release 1.1. | Produkt / Backend |
| **Fehlende hinterlegte Helfertermine verhindern Buchung** (`UC-09`, Ausnahme `6e`) | PB-01, PB-03, PB-04 Teil 2 | Hoch | Sicherstellen, dass die Mitgründerin (Rosa) vorab Termine eingetragen hat (`F-130`) und ein klarer Hinweis erscheint, falls kein Slot frei ist. | Produkt / Frontend |
| **Vermischung von Test- und Produktivlogik** (Konsolensimulation aus Ist-Ablauf) | PB-04, PB-05 | Mittel | Testschritte strikt kapseln und bis Release 1.1 vollständig aus dem Produktivpfad sowie dem PlantUML-Soll-Diagramm bereinigen. | QA / Architektur |
| **Abweichende Zeitziele im Usability-Test** (`ReqMOB-N020`: ≤ 20 min vs. `AK-N020-2`: Ø ≤ 5 min) | PB-02 (Abnahme 1.0) | Niedrig | Vor der Abnahmephase (ab 2027-03-08) einheitliche Messvorgabe für den Test mit der Zielgruppe 65+ dokumentieren. | UX / QA |

### Abhängigkeiten

| Abhängigkeit | Betrifft Item / Release | Muss erledigt sein bis | Verantwortlich |
| :--- | :--- | :--- | :--- |
| Schnittstelle `Terminvergabe` (`Terminverwaltung`) und Datenzugriff auf Helferprofile (`Rollen-u. Nutzerverwaltung`) gemäß Review `R1`–`R3` abgestimmt | PB-01, PB-02 (Sprint 1) | 2027-01-15 | Architektur / Backend |
| Konfliktprüfung (Sperrmechanismus) und Offline-Zwischenspeicherung (`AK-030-2`, `AK-030-4`) technisch festgelegt | PB-03 (Sprint 1) | 2027-01-22 | Produkt / Backend |
| Voraussetzung aus Vorgänger-Features: Zuweisung durch technischen Leiter (`F-080`) und Terminpflege durch Mitgründerin (`F-130`) stehen als Testdaten bereit | Sprint 1 / Release 1.0 | 2027-01-29 | Backend / QA |
| Abstimmung der Kontaktabfrage (`F-010` / `AK-010-*`), Ersatzteildaten (`F-040`, `F-050`) und Statusübergang „Ersatzteil vorhanden“ für Reparaturterminbuchung (`F-060`) | PB-04 Teil 2 (Release 1.1) | 2027-04-09 | Produkt / Architektur / Backend |