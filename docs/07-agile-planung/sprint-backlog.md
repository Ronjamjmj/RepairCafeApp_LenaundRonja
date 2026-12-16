## Sprint Backlog – Sprint 1


* **Sprint-Ziel:** [Hilfesuchende können ihren zugewiesenen Helfer samt freien Zeitfenstern einsehen und einen Diagnosetermin konfliktfrei buchen.]
* **Ausgewählte Item-IDs:** [PB-01, PB-02, PB-03] *(Gesamtaufwand: [16] Story Points)*

### Aufgabenplanung (Implementierung, Integration & Tests)

| Item-ID | Task-ID | Kategorie | Konkreter Arbeitsschritt (Task) | Zugehörige AK / Anforderungen | Verantwortlich | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| PB-01 | T-01.1 | Implementierung | [Backend-Endpunkte für paralleles Laden von Helferprofil und freien Terminen entwickeln] | [F-030, UC-04, R1, R3] | Backend | In Arbeit |
| PB-01 | T-01.2 | Integration | [Datenabruf ins Frontend einbinden; Ladeanzeige (> 1 s) und Timeout-Hinweis (15 s) integrieren] | [AK-N030-2] | Frontend | Offen |
| PB-01 | T-01.3 | Test | [Lasttest mit 200 gleichzeitigen Nutzern (4G) durchführen; Antwortzeit ≤ 2 s prüfen] | [AK-N030-1, ReqMOB-N030] | QA | Offen |
| PB-02 | T-02.1 | Implementierung | [UI-Ansicht für Helferprofil (inkl. Bewertung) und freie Terminslots erstellen] | [F-030, ReqMOB-N010] | Frontend | In Arbeit |
| PB-02 | T-02.2 | Integration | [Echte Backend-Daten aus PB-01 in die Terminübersicht einbinden] | [UC-04, UC-05] | Frontend | Offen |
| PB-02 | T-02.3 | Test | [Barrierefreiheits-Test (200 % Schrift, Kontrast ≥ 4,5:1) und Usability-Test (Zielgruppe 65+) durchführen] | [ReqMOB-N010, AK-N020-1 bis 4] | QA / UX | Offen |
| PB-03 | T-03.1 | Implementierung | [Buchungslogik inkl. Sperrmechanismus gegen Doppelbuchungen in Terminverwaltung umsetzen] | [F-030, UC-05, R1] | Backend | Offen |
| PB-03 | T-03.2 | Integration | [Fehlerdialog bei vergebenem Termin + Neuladen der Liste sowie Offline-Retry im Frontend anbinden] | [AK-030-2, AK-030-4, ReqMOB-N110] | Backend / Frontend | Offen |
| PB-03 | T-03.3 | Test | [Konflikttest (2 Geräte buchen zeitgleich denselben Termin) und Offline-Test (Flugmodus) durchführen] | [AK-030-1, AK-030-2, AK-030-4] | QA | Offen |

---
## Definition of Done (DoD)
- Alle Akzeptanzkriterien (AK) sind erfüllt und durch Tests nachweislich abgenommen.
- Code ist in der Versionsverwaltung (Git) integriert, kompiliert fehlerfrei und besteht alle Unit-Tests.
- Code ist dokumentiert (JavaDoc, UML-Diagramme) und entspricht den Coding Guidelines.
- Code ist in der Testumgebung deployt und erfolgreich getestet (Integrationstest, Systemtest, Usability-Test).
- Alle Änderungen sind im Änderungsprotokoll dokumentiert und die Dokumentation ist auf dem aktuellen Stand.
- Alle relevanten Stakeholder haben die Änderungen abgenommen und die Freigabe erteilt.