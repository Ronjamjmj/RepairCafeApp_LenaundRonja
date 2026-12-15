# Releaseplanung: Diagnosetermin buchen (Repair-Café-App)

## 1. Zeitplan

| Titel | Start | Ende | Typ | Bezug zu Sprint / Planung |
| :--- | :--- | :--- | :--- | :--- |
| Sprint 1: Kernablauf Diagnosetermin (PB-01 bis PB-03) | 2027-01-11 | 2027-01-29 | Sprint | Sprint 1 (16 Story Points) – Auswahl, Übersicht & konfliktfreie Buchung |
| Release 1.0: Restliche Entwicklung & Integration (PB-04) | 2027-02-01 | 2027-03-05 | Phase | Statuskopplung & Benachrichtigung (ohne Konsolensimulation) |
| Release 1.0: Test, Barrierefreiheits- & Usability-Abnahme | 2027-03-08 | 2027-03-26 | Phase | Prüfung gemäß DoD (200 % Schrift, Testgruppe 65+, Lasttest 200 Nutzer) |
| Go-live 1.0 | 2027-04-01 | 2027-04-01 | Meilenstein | Produktivstart Kernprozess Diagnosetermin |
| Release 1.1: Entwicklung & Modell-Bereinigung (PB-04 / PB-05) | 2027-04-05 | 2027-05-28 | Phase | Optionale SMS-Erinnerung (24 h vorher), Testbereinigung & PlantUML-Soll |
| Go-live 1.1 | 2027-06-15 | 2027-06-15 | Meilenstein | Produktivstart Erweiterungen & bereinigtes Soll-Modell |

---

## 2. Release-Scope (verknüpft mit Product & Sprint Backlog)

| Item-ID | Feature / Arbeitspaket | Release | Sprint-Zuordnung | Story Points | Priorität | Status | Verantwortlich |
| :--- | :--- | :--- | :--- | :---: | :--- | :--- | :--- |
| **PB-01** | Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil inkl. Bewertung) | Release 1.0 | Sprint 1 | 5 | Hoch | In Arbeit | Backend / Frontend |
| **PB-02** | Terminübersicht erstellen und anzeigen (barrierearm nach ReqMOB-N010 / N020) | Release 1.0 | Sprint 1 | 3 | Hoch | In Arbeit | Frontend |
| **PB-03** | Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“ & Offline-Retry) | Release 1.0 | Sprint 1 | 8 | Hoch | Offen | Backend / Frontend |
| **PB-04 (Teil 1)** | Statuskopplung Reparaturanfrage („Diagnosetermin vereinbart“) & In-App-/Kalender-Bestätigung (`F-140`, `AK-030-1`) | Release 1.0 | Nach Sprint 1 | 3 | Hoch | Offen | Backend / Frontend |
| **PB-04 (Teil 2)** | Echte SMS-Erinnerung 24 h vor Termin inkl. Retry & E-Mail-Fallback (`F-100`, `AK-100-1` bis `4`, `ReqMOB-N060`) | Release 1.1 | Release 1.1 | 2 | Mittel | Offen | Backend / Frontend |
| **PB-05** | Bereinigung Testschritte (Entfernung Konsolensimulation) und Angleichung PlantUML-Soll-Diagramm (`R1`–`R3`) | Release 1.1 | Release 1.1 | 3 | Mittel | Offen | QA / Architektur |

---

## 3. Qualitätssicherung & Abnahmekriterien (aus Definition of Done)

Jedes Release-Inkrement wird vor dem Go-live verbindlich gegen die **Definition of Done (DoD)** geprüft:

* **Repository & Integration:** Quellcode ist im Team-Repository gemerged und ohne Konsolensimulation in Frontend, Backend und gemeinsame Persistenz/Datenbank (`R2`) integriert.
* **Funktionale Akzeptanzkriterien (`AK-030-*`, `AK-100-*`):** Buchungsbestätigung < 60 s, Konfliktmeldung bei vergebenem Termin, Erhalt der Auswahl bei Verbindungsabbruch (Flugmodus) sowie Kontaktverweis ohne passenden Helfer (`AK-030-3`).
* **Nicht-funktionale Qualitätsziele:**
  * **Performance (`ReqMOB-N030`):** Terminansicht lädt bei 200 gleichzeitigen Nutzern (4G) in ≤ 2 s (95. Perzentil); Ladeanzeige ab > 1 s (`AK-N030-2`).
  * **Barrierefreiheit & Usability (`ReqMOB-N010`, `ReqMOB-N020`):** Lesbar bei 200 % Schriftgröße (Kontrast ≥ 4,5:1); ≥ 4 von 5 Testpersonen (65+) schließen die Buchung ohne Hilfe ab (`AK-N020-1` bis `4`).
  * **Datenschutz & Testabdeckung (`ReqMOB-N040`, `ReqMOB-N050`, `ReqMOB-N080`):** EU-Datenhaltung, rollenbasierter Schutz der Telefonnummer und ≥ 80 % Backend-Testabdeckung.| Produkt / Frontend |