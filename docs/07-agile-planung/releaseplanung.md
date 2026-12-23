# Releaseplanung: Diagnosetermin buchen (Repair-Café-App)

## 1. Zeitplan

| Titel | Start | Ende | Typ | Bezug zu Sprint / Planung |
| :--- | :--- | :--- | :--- | :--- |
| Sprint 1: Kernablauf Diagnosetermin (PB-01 bis PB-03) | 2027-01-11 | 2027-01-29 | Sprint | Sprint 1 (16 Story Points) – Auswahl, Übersicht & konfliktfreie Buchung |
| Release 1.0: Restliche Entwicklung & Integration (PB-04 Teil 1) | 2027-02-01 | 2027-03-05 | Phase | Statuskopplung & In-App-/Kalender-Bestätigung (ohne Konsolensimulation) |
| Release 1.0: Test, Barrierefreiheits- & Usability-Abnahme | 2027-03-08 | 2027-03-26 | Phase | Nacharbeit aus Testnotiz (`ECONNRESET`, Kontrast 4,38:1) + 200-%- & 65+-Test |
| Go-live 1.0 | 2027-04-01 | 2027-04-01 | Meilenstein | Produktivstart Kernprozess Diagnosetermin |
| Release 1.1: Entwicklung & Modell-Bereinigung (PB-04 Teil 2 / PB-05) | 2027-04-05 | 2027-05-28 | Phase | Anmeldung & Kontaktabfrage, Ersatzteilempfehlung, Reparaturtermin buchen, Testbereinigung & PlantUML-Soll |
| Go-live 1.1 | 2027-06-15 | 2027-06-15 | Meilenstein | Produktivstart Folgeprozess & bereinigtes Soll-Modell |

---

## 2. Release-Scope (verknüpft mit Product & Sprint Backlog)

| Item-ID | Feature / Arbeitspaket | Release | Sprint-Zuordnung | Story Points | Priorität | Status | Verantwortlich |
| :--- | :--- | :--- | :--- | :---: | :--- | :--- | :--- |
| **PB-01** | Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil inkl. Bewertung) | Release 1.0 | Sprint 1 | 5 | Hoch | In Arbeit (Nacharbeit: 49× `ECONNRESET`, kein 4G-Test) | Backend / Frontend |
| **PB-02** | Terminübersicht erstellen und anzeigen (barrierearm nach ReqMOB-N010 / N020) | Release 1.0 | Sprint 1 | 3 | Hoch | In Arbeit (Nacharbeit: Sternfarbe 4,38:1; 200 % & 65+ offen) | Frontend |
| **PB-03** | Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“ & Offline-Retry) | Release 1.0 | Sprint 1 | 8 | Hoch | Offen | Backend / Frontend |
| **PB-04 (Teil 1)** | Statuskopplung Reparaturanfrage („Diagnosetermin vereinbart“) & In-App-/Kalender-Bestätigung (`F-140`, `AK-030-1`) | Release 1.0 | Nach Sprint 1 | 3 | Hoch | Offen | Backend / Frontend |
| **PB-04 (Teil 2)** | Anmeldung & Kontaktabfrage (`F-010`, `US1`, `UC-01`), Ersatzteilempfehlung erfassen/einsehen (`F-040`, `F-050`, `US4`, `US6`, `UC-08`) sowie Reparaturtermin buchen (`F-060`, `US4`, `UC-06`) | Release 1.1 | Release 1.1 | 5 | Hoch | Offen | Backend / Frontend |
| **PB-05** | Bereinigung Testschritte (Entfernung Konsolensimulation) und Angleichung PlantUML-Soll-Diagramm (`R1`–`R3`) | Release 1.1 | Release 1.1 | 3 | Mittel | Offen | QA / Architektur |

---

## 3. Qualitätssicherung & aktueller Prüfbefund (R1)

Jedes Release-Inkrement wird vor dem Go-live verbindlich gegen die **Definition of Done (DoD)** geprüft. **Aktueller Stand laut Testnotiz in `integration.md`:**

* **Performance (`ReqMOB-N030`):** 151/200 lokale Seitenlade-Simulationen erfolgreich (p95 = 231 ms), **49× `ECONNRESET`** – **kein 4G-Test**. Abbruchursache muss vor Go-live 1.0 behoben werden.
* **Kontrast (`ReqMOB-N010`):** Sternfarbe liegt bei **4,38:1** (Ziel: ≥ 4,5:1).
* **Noch nicht durchgeführt:** 200-%-Darstellungstest (`ReqMOB-N010`) und Usability-Test mit der Zielgruppe 65+ (`ReqMOB-N020`).
* **Datenschutz & Testabdeckung (`ReqMOB-N040`, `ReqMOB-N050`, `ReqMOB-N080`):** EU-Datenhaltung, rollenbasierter Schutz der Telefonnummer und ≥ 80 % Backend-Testabdeckung.

---

## 4. Risiken und Abhängigkeiten

### Risiken

| Risiko | Betrifft | Auswirkung | Maßnahme | Verantwortlich |
| :--- | :--- | :--- | :--- | :--- |
| **Instabilität unter paralleler Last (49/200 `ECONNRESET`)** | PB-01, PB-03 (Release 1.0) | Hoch | Verbindungsaufbau/Server-Backlog im Backend prüfen und Lasttest unter simulierter 4G-Verbindung wiederholen. | Backend / QA |
| **Verfehlter Kontrast (4,38:1) & fehlende 200-%-/65+-Tests** | PB-02 (Release 1.0) | Mittel | Sternfarbe auf ≥ 4,5:1 anpassen; 200-%-Skalierung und 65+-Test vor Go-live 1.0 verbindlich durchführen. | Frontend / UX |
| **Race Condition bei gleichzeitiger Buchung** (`AK-030-2`) | PB-03 (Sprint 1) & PB-04 Teil 2 (Release 1.1) | Hoch | Atomares Locking/Verfügbarkeitsprüfung in `Terminverwaltung` (`R1`) für Diagnose- und Reparaturtermine; Rücksprung mit Meldung „Dieser Termin ist leider nicht mehr frei“ und Neuladen der Liste. | Backend |
| **Uneinheitliche Pflichtfelder bei Anmeldung & Kontaktabfrage** (`US1` Pflicht-Telefonnummer vs. `F-010` Telefonnummer und/oder E-Mail) | PB-04 Teil 2 (Release 1.1) | Mittel | Verbindliche Festlegung der Kontaktfeld-Validierung (`AK-010-1` bis `4`) und rollenbasierte Sichtbarkeit der Kontaktdaten (`ReqMOB-N050`) vor Start von Release 1.1. | Produkt / Backend |
| **Fehlende hinterlegte Helfertermine verhindern Buchung** (`UC-09`, Ausnahme `6e`) | PB-01, PB-03, PB-04 Teil 2 | Hoch | Sicherstellen, dass die Mitgründerin (Rosa) vorab Termine eingetragen hat (`F-130`) und ein klarer Hinweis erscheint, falls kein Slot frei ist. | Produkt / Frontend |
| **Vermischung von Test- und Produktivlogik** (Konsolensimulation aus Ist-Ablauf) | PB-04, PB-05 | Mittel | Testschritte strikt kapseln und bis Release 1.1 vollständig aus dem Produktivpfad sowie dem PlantUML-Soll-Diagramm bereinigen. | QA / Architektur |

### Abhängigkeiten

| Abhängigkeit | Betrifft Item / Release | Muss erledigt sein bis | Verantwortlich |
| :--- | :--- | :--- | :--- |
| Schnittstelle `Terminvergabe` (`Terminverwaltung`) und Datenzugriff auf Helferprofile (`Rollen-u. Nutzerverwaltung`) gemäß Review `R1`–`R3` abgestimmt | PB-01, PB-02 (Sprint 1) | 2027-01-15 | Architektur / Backend |
| Konfliktprüfung (Sperrmechanismus) und Offline-Zwischenspeicherung (`AK-030-2`, `AK-030-4`) technisch festgelegt | PB-03 (Sprint 1) | 2027-01-22 | Produkt / Backend |
| Voraussetzung aus Vorgänger-Features: Zuweisung durch technischen Leiter (`F-080`) und Terminpflege durch Mitgründerin (`F-130`) stehen als Testdaten bereit | Sprint 1 / Release 1.0 | 2027-01-29 | Backend / QA |
| Abstimmung der Kontaktabfrage (`F-010` / `AK-010-*`), Ersatzteildaten (`F-040`, `F-050`) und Statusübergang „Ersatzteil vorhanden“ für Reparaturterminbuchung (`F-060`) | PB-04 Teil 2 (Release 1.1) | 2027-04-09 | Produkt / Architektur / Backend |
```[cite: 13]