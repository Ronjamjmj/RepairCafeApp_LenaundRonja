# Sprintplanung für Agile Planung Produktbacklog 

## Geordnetes Backlog

`Story Points` = geschätzter Restaufwand; Reihenfolge = Priorität. `offen` = im Testbeispiel nicht nachweislich Done. `grob` = noch zu konkretisieren, nicht sprintreif.

| Rang | Item-ID | Funktion / Arbeit | Quellen (Story, Szenario, Anforderung) | Akzeptanzkriterien / Prüfnachweis | Story Points | Abhängigkeit | Release | Priorität | Status | Verantwortlich |
| :--- | :--- | :--- | :--- | :--------- | :---: | :--- | :--- | :--- | :--- | :--- |
| 1 | PB-01 | Terminauswahl öffnen und paralleles Laden (Freie Termine & Helferprofil) | | | | – | Release 1.0 | Hoch | In Arbeit | Backend / Frontend |
| 2 | PB-02 | Terminübersicht erstellen und anzeigen | | | | PB-01 | Release 1.0 | Hoch | In Arbeit | Frontend |
| 3 | PB-03 | Konfliktprüfung und Buchung (Diagnosetermin buchen inkl. Rücksprung bei „Termin vergeben“) | | | | PB-01, PB-02 | Release 1.0 | Hoch | Offen | Backend |
| 4 | PB-04 | Statuskopplung Reparaturanfrage (Diagnosetermin vereinbart); Echte UI- und Benachrichtigungsbestätigung (statt Konsolensimulation) | | | | PB-03 | Release 1.0 / 1.1 | Mittel / Hoch | Offen | Backend / Frontend |
| 5 | PB-05 | Bereinigung Testschritte und Erstellung eines neuen angeglichenen PlantUML-Soll-Diagramm | | | | PB-03 | Release 1.1 | Mittel | Offen | QA / Architektur |