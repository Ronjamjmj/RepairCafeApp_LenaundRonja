# Sprintplanung für Agile Planung Produktbacklog

## Geordnetes Backlog

`Story Points` = geschätzter Restaufwand; Reihenfolge = Priorität. `offen` = im Testbeispiel nicht nachweislich Done. `grob` = noch zu konkretisieren, nicht sprintreif.

| Rang | Item-ID | Funktion / Arbeit | Quellen (Story, Szenario, Anforderung) | Akzeptanzkriterien / Prüfnachweis | Story Points | Abhängigkeit | Release | Priorität | Status | Verantwortlich |
| :--- | :--- | :--- | :--- | :--------- | :---: | :--- | :--- | :--- | :--- | :--- |
| 1 | PB-01 | Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil) | US3, US11; Szenario Sabine (Kap. 2); UC-04, UC-05, UC-09; F-030, F-130, ReqMOB-N030; FE-3 | **AK-N030-1 / AK-N030-2:** Anzeige der freien Termine und des zugewiesenen Helferprofils (inkl. Bewertung) bei 200 gleichzeitigen Nutzern (4G-Simulation) in ≤ 2 s (95. Perzentil); Ladeanzeige ab > 1 s Wartezeit, Fehlermeldung nach 15 s ohne Datenverlust. | 5 | – | Release 1.0 | Hoch | In Arbeit | Backend / Frontend |
| 2 | PB-02 | Terminübersicht erstellen und anzeigen | US3; Szenario Sabine (Kap. 2); UC-04, UC-05; F-030, ReqMOB-N010, ReqMOB-N020; FE-3 | **AK-030-1 / AK-N020-3 / AK-N020-4:** Übersichtsseite mit Datum, Uhrzeit, Ort und Helfername ist bei 200 % Systemschriftgröße und Kontrast ≥ 4,5:1 lesbar; ≥ 4 von 5 Testpersonen (65+) schließen Buchung ohne Hilfe in ≤ 20 min (Ø ≤ 5 min, max. ≤ 2 Fehlbedienungen) ab. | 3 | PB-01 | Release 1.0 | Hoch | In Arbeit | Frontend |
| 3 | PB-03 | Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“) | US3; Szenario Sabine (Kap. 2); UC-02 (Schritt 6), UC-05; F-030, ReqMOB-N030, ReqMOB-N110; FE-3; R1 (`Terminvergabe`) | **AK-030-1 / AK-030-2 / AK-030-4:** Keine Doppelbuchung bei parallelem Zugriff (2 Testgeräte); bei vergebenem Termin erscheint „Dieser Termin ist leider nicht mehr frei“ mit aktualisierter Liste; bei Verbindungsabbruch (Flugmodus) bleibt Auswahl erhalten („Erneut versuchen“). | 8 | PB-01, PB-02 | Release 1.0 | Hoch | Offen | Backend |
| 4 | PB-04 | Statuskopplung Reparaturanfrage (Diagnosetermin vereinbart); Echte UI- und Benachrichtigungsbestätigung (statt Konsolensimulation) | US3, US4; Szenario Sabine (Kap. 2–3); UC-02 (Nachbedingung, Schritt 6 & 12), UC-05, UC-07; F-030, F-100, F-140, ReqMOB-N060; FE-3, FE-6; R1, R3 | **AK-030-1 / AK-100-1 / AK-100-3 / AK-100-4:** Buchungsbestätigung erscheint innerhalb von 60 s in der App und im Kalender des Helfers (F-140); Status der Reparaturanfrage wechselt auf „Diagnosetermin vereinbart“; optionale SMS-Erinnerung 24 h vor Termin (≥ 99 % Zustellung innerhalb 10 min, Retry nach 5/15 min). | 5 | PB-03 | Release 1.0 / 1.1 | Mittel / Hoch | Offen | Backend / Frontend |
| 5 | PB-05 | Bereinigung Testschritte und Erstellung eines neuen angeglichenen PlantUML-Soll-Diagramm | Übung 5 Reviewprotokoll (R1–R3); UC-02, UC-05; F-030, F-140, ReqMOB-N080 | **Review- & QS-Prüfnachweis:** Bereinigte Testfälle ohne Konsolensimulations-Artefakte; PlantUML-Soll-Diagramm bildet Schnittstellen (`Terminvergabe`, `Benachrichtigungsversand`, `Persistenz`) gemäß R1–R3 konsistent ab; Review-Abnahme durch QA & Architektur. | 3 | PB-03 | Release 1.1 | Mittel | Offen | QA / Architektur |

## 2. Sprint Backlog – Sprint 1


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