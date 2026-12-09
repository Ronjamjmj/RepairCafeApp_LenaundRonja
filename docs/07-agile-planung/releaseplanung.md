# Releaseplanung: Diagnosetermin buchen

## 1. Zeitplan

| Titel | Start | Ende | Typ |
| :--- | :--- | :--- | :--- |
| Release 1.0: Konzept und Entwicklung | 2027-01-11 | 2027-03-05 | Phase |
| Release 1.0: Test und Abnahme | 2027-03-08 | 2027-03-26 | Phase |
| Go-live 1.0 | 2027-04-01 | 2027-04-01 | Meilenstein |
| Release 1.1: Entwicklung | 2027-04-05 | 2027-05-28 | Phase |
| Go-live 1.1 | 2027-06-15 | 2027-06-15 | Meilenstein |

## 2. Release-Scope

| Feature | Release | Priorität | Status | Verantwortlich |
| :--- | :--- | :--- | :--- | :--- |
| Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil) | Release 1.0 | Hoch | In Arbeit | Backend / Frontend |
| Terminübersicht erstellen und anzeigen | Release 1.0 | Hoch | In Arbeit | Frontend |
| Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“) | Release 1.0 | Hoch | Offen | Backend |
| Statuskopplung Reparaturanfrage (Diagnosetermin vereinbart) | Release 1.0 | Mittel | Offen | Backend |
| Echte UI- und Benachrichtigungsbestätigung (statt Konsolensimulation) | Release 1.1 | Hoch | Offen | Frontend / Backend |
| Bereinigung Testschritte und Angleichung PlantUML-Soll-Diagramm | Release 1.1 | Mittel | Offen | QA / Architektur |

## 3. Risiken und Abhängigkeiten

### Risiken

| Risiko | Auswirkung | Maßnahme | Verantwortlich |
| :--- | :--- | :--- | :--- |
| Race Condition zwischen Auswahl und Buchung bei gleichzeitigen Zugriffen | Hoch | Atomare Verfügbarkeitsprüfung direkt vor dem Speichern sowie Meldung „Termin vergeben“ mit Rücksprung | Backend |
| Unklare Anforderungen an die Bestätigung (UI vs. E-Mail/Push) | Mittel | Klärung vor Entwicklungsstart und saubere Trennung zwischen Release 1.0 und Release 1.1 | Produkt / Architektur |
| Vermischung von Test- und Produktivlogik aus dem Ist-Ablauf | Mittel | Test-spezifische Schritte (z. B. Testabbrüche, zweite Testanfrage) kapseln und Produktivpfad bereinigen | QA / Entwicklung |

### Abhängigkeiten

| Abhängigkeit | Betrifft Release | Muss erledigt sein bis | Verantwortlich |
| :--- | :--- | :--- | :--- |
| Datenmodell und Schnittstellen für Freie Termine, Helferprofil und Reparaturanfrage abgestimmt | Release 1.0 | 2027-01-22 | Architektur / Backend |
| Klärung der Konfliktprüfung (Auswahlzeitpunkt vs. Buchungszeitpunkt) | Release 1.0 | 2027-01-29 | Produkt / Backend |
| Festlegung der Benachrichtigungskanäle für die echte Bestätigung | Release 1.1 | 2027-04-09 | Produkt / Frontend |