# Implementierungsprotokoll – Helferzuweisung

## Ausschnitt

- Fachliche Quelle: US7 aus `docs/01-anforderungen/user-stories.md`.
- Gewählter Ablauf: Eine Reparaturanfrage mit Fachgebiet erhält einen Helfer, der die Helferrolle und dasselbe Fachgebiet besitzt.
- Hauptfall: Passender Helfer wird zugewiesen und der Anfragestatus wird auf `ZUGEWIESEN` gesetzt.
- Fehlerfall: Helfer mit anderem Fachgebiet wird abgelehnt; Status und Helferzuweisung bleiben unverändert.

## Diagrammumsetzung

- `IAnfrageverwaltung` bildet eine klare Schnittstelle der Anfrage-/Geräteverwaltung ab.
- `Anfrageverwaltung` kapselt die Zuweisungslogik.
- `Nutzerverwaltung` bildet die Rollen-/Nutzerverwaltung ab und prüft Rolle sowie Fachgebiet.
- `Reparaturanfrage` speichert Status, Fachgebiet und zugewiesenen Helfer.
- Die bestehende Fachgrenze wurde bewusst genutzt: Fachgebiet und Helferrolle bleiben in der Nutzerverwaltung prüfbar, der Anfrage-Lebenszyklus liegt in der Anfrageverwaltung.

## Testfälle

Die Testfälle standen vor der Ausführung fest.

| Fall | Ausgangslage | Eingabe | Erwartetes Ergebnis | Tatsächliche Ausführung |
|---|---|---|---|---|
| Hauptfall | Offene Anfrage für `KÜCHENGERÄTE`; Jonas hat Rolle `HELFER` und Fachgebiet `KÜCHENGERÄTE` | Zuweisung über `IAnfrageverwaltung.helferZuweisen` | Rückgabewert `true`, Status `ZUGEWIESEN`, Jonas als Helfer | Ausgeführt: `true`, `ZUGEWIESEN`, `Jonas Keller` |
| Fehlerfall | Neue offene Anfrage für `KÜCHENGERÄTE`; Martin hat Rolle `HELFER`, aber Fachgebiet `ALLGEMEIN` | Zuweisungsversuch für Martin | Rückgabewert `false`, Status bleibt `OFFEN`, kein Helfer zugewiesen | Ausgeführt: `false`, `OFFEN`, Helfer bleibt `null` |

## Ausführung

- Kompiliert mit `javac -d out src/*.java`.
- Ausgeführt mit `java -cp out Main`.
- Tatsächliche Ausgabe enthält den erfolgreichen Hauptfall und den abgelehnten Fehlerfall.

## Vorschläge und Entscheidungen

- Übernommen: Eine passende Rolle und ein passendes Fachgebiet sind Voraussetzungen für die Zuweisung.
- Übernommen: Zuweisungsentscheidungen laufen über eine Schnittstelle statt direkter Manipulation durch `Main`.
- Bewusst zurückgestellt: Auswahl nach Verfügbarkeit, Terminen und mehreren gleich passenden Helfern wird nicht implementiert, da dafür der gewählte Ausschnitt und die vorhandenen Datenstrukturen keine vollständige Grundlage bieten.
- Bewusst verworfen: Keine künstliche Datenbank, Framework-Abhängigkeit oder zusätzliche Vererbungsstruktur.
- Keine fachlichen Regeln wurden stillschweigend erweitert; Demo-Nutzer und Demo-Fachgebiete kennzeichnen den bisherigen vereinfachten Stand.

## Modellabweichungen

- Keine Änderung an den Anforderungen oder Diagrammen aus Übung 5.
- Die Schnittstellen in Java bilden die Verantwortungsgrenzen der Komponenten aus dem Komponentendiagramm vereinfacht ab.
