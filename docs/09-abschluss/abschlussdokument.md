# Abschlussdokument – Repair-Café-App (Übungen 1–9)

**Team:** Lena & Ronja  
**Repository-Stand / Tag:** `main` (Prototyp Release 1.0 / `SWE1/prototype_R1`)  
**Datum:** 24. Dezember 2026

---

## 1. Vision und Anforderungen

### 1.1 Problem und Zielgruppe
- **Problem:** Repair Cafés sind oft nur über Flyer oder Mundpropaganda bekannt, es entstehen lange Warteschlangen, und benötigte Ersatzteile fehlen häufig am Reparaturtag. Ältere oder technisch unerfahrene Personen scheuen komplizierte Formulare und Fachbegriffe; Ehrenamtliche koordinieren sich bisher verstreut über WhatsApp, E-Mail, Excel und handschriftliche Listen.
- **Zielgruppe / Personas:**
  - **Sabine Weber (67, Hilfesuchende):** Möchte ihr defektes Gerät (z. B. Kaffeemaschine) günstig, selbstständig und ohne Fachbegriffe reparieren lassen.
  - **Jonas Keller (25, Reparatur-Helfer):** Möchte Anfragen nach Fachgebiet filtern, Fotos vorab sehen und Termine flexibel planen.
  - **Rosa Müller (52, Mitgründerin):** Koordiniert Ehrenamtliche, pflegt Helfertermine und benötigt Auswertungen für die Stadt.
  - **Martin Hoffmann (58, technischer Mitgründer):** Prüft Anfragen fachlich und weist sie anhand von Fähigkeiten passenden Helfern zu.
- **Zugehörige Artefakte:** `personas.md`, `szenarien.md`, `user-stories.md`

### 1.2 Anforderungen im Prototyp (R1-Fokus)
- **Umgesetzt / adressiert:**
  - `F-030` (Diagnosetermin buchen), `F-140` (Terminbestätigung/Status für Helfer), `FE-3` (Terminbuchung)
  - Bezüge zu `ReqMOB-N010` (Barrierefreiheit: 200 % Schriftgröße, Kontrast ≥ 4,5:1), `ReqMOB-N020` (Usability für Zielgruppe 65+), `ReqMOB-N030` (Antwortzeit Terminansicht ≤ 2 s bei 200 Nutzern), `ReqMOB-N090` (Browsernutzung ab 1366 × 768 px) und `ReqMOB-N110` (kein Datenverlust bei Störung)
- **Bewusst noch nicht in R1:**
  - Vollständige Kurzregistrierung / Kontaktabfrage (`F-010`, `AK-010-1` bis `4`)
  - Ersatzteilempfehlung erfassen/einsehen (`F-040`, `F-050`) und Reparaturtermin buchen (`F-060`)
  - Echte SMS-Erinnerung 24 Stunden vor dem Termin (`F-100`, `UC-07`)
  - Bewusst ausgeschlossen: Ersatzteil-Shop mit Bezahlung (`FE-10`)
- **Zugehöriges Artefakt:** `anforderungen.md`

---

## 2. Modellierung (Übungen 4–6)

- **Use-Case-Diagramm & strukturierter Anwendungsfall:** Abgrenzung der 13 wichtigsten Anwendungsfälle (`UC-01` bis `UC-13`), Zuordnung zu den vier Personas sowie dem externen System `SMS-Dienst` und Klärung der Ausnahmepfade (`5e` kein passender Helfer, `6e` kein freier Termin, `7a` Sofortreparatur). → `use-case-diagramm.md`
- **Objekt- und Zustandsdiagramm:** Konkretisierung des Szenarios „Sabines Kaffeemaschine“ (`Ist_Diagnosetermin_Objekt.png`, `aktivitätsdiagramm_OBJECT.png`) und der Lebenszyklus-Zustände einer Reparaturanfrage bzw. eines Terminslots (`FREI`, `GEBUCHT`, `ABGESCHLOSSEN`, `ABGESAGT`). → `docs/06-aktivitaetsdiagramm/`
- **Klassendiagramm (`klassendiagramm_update.mmd`):** Modelliert die fachliche Domäne mit `Nutzer`, `Benutzerkonto`, abstrakter `Kontaktangabe` (`Telefonnummer`, `EmailAdresse`), `Reparaturanfrage`, `Geraet`, `Foto`, `Ersatzteilempfehlung`, `Termin` (Enums `TerminArt`, `TerminStatus`) sowie kanaloffener `Benachrichtigung` über `IBenachrichtigungsdienst`.
- **Komponentendiagramm & Review (`komponentendiagramm_analog.jpg`, `komponentendiagramm.png`, `reviewprotokoll.md`):**
  - Die Handskizze (`komponentendiagramm_analog.jpg`) zerlegt den Gesamtprozess in Schnittstellen (`IAnmeldung`, `IKontaktabfrage`, `IAnfrageverwaltung`, `IRollenverwaltung`, `ITerminplanung`, `IBenachrichtigung`, `IErsatzteilempfehlung`).
  - Das digitale Modell (`komponentendiagramm.png`) verdichtet die Architektur auf `Terminverwaltung`, `Benachrichtigungsverwaltung`, `Anfrage-u. Geräteverwaltung`, `Rollen-u. Nutzerverwaltung`, `Persistenz / Datenbank` und den externen `SMS-Dienst`.
  - Das Review (`R1`–`R3`) bestätigte die Trennung von `Terminverwaltung` (`Terminvergabe`), gemeinsamer `Persistenz / Datenbank` und `Anfrage-u. Geräteverwaltung` / `Rollen-u. Nutzerverwaltung`.
- **Aktivitätsdiagramme (`aktivitaet-ist_2.puml`, `Soll_Diagnosetermin_PIN.png`, `Soll_Diagnosetermin_update.puml`):**
  - `aktivitaet-ist_2.puml` dokumentiert den ursprünglichen Ablauf inkl. doppelter Buchungs-/Suchschleifen und Konsolensimulation.
  - `Soll_Diagnosetermin_PIN.png` und `Soll_Diagnosetermin_update.puml` straffen die Schleifen, ergänzen den Statuswechsel auf *„Diagnosetermin vereinbart“* und trennen die UI-Rückmeldung von der Konsole.

---

## 3. Agile Planung (Übung 7)

### 3.1 Warum diese Funktionen für Release 1.0 (R1)?
- **Auswahlkriterien:** `PB-01`, `PB-02`, `PB-03` (16 Story Points in Sprint 1: `2026-12-28` bis `2027-01-15`) und `PB-04 (Teil 1)` bilden den kleinsten durchgängigen Kernprozess mit direktem Nutzen für Sabine (zugewiesenen Helfer ansehen, freie Slots prüfen, Diagnosetermin konfliktfrei buchen, Bestätigung erhalten). Sie sind zudem Voraussetzung für nachgelagerte Features (`FE-4`, `FE-6`), während ein Ersatzteil-Shop (`FE-10`) wegen Haftungs- und Zahlungsaufwand bewusst ausgeschlossen wurde.
- **Abgrenzung zu Release 1.1 (`2027-03-22` bis `2027-05-14`, Go-live `2027-05-28`):** `PB-04 (Teil 2)` (Anmeldung & Kontaktabfrage `F-010`, Ersatzteilempfehlung `F-040`/`F-050`, Reparaturtermin `F-060`) sowie `PB-05` (Testbereinigung & Angleichung des PlantUML-Soll-Diagramms).
- **Zugehörige Artefakte:** `productbacklog.md`, `sprint-backlog.md`, `releaseplanung.md`

---

## 4. Implementierung und Tests (Übungen 8–9)

### 4.1 Was umgesetzt ist
- **Java-Backend (In-Memory) & Browser-Prototyp:** `ServerMain`, `SWE1LocalHttpServer`, `Terminverwaltung` sowie `prototype/index.html` (`SWE1/prototype_R1/index.html`).
- **Funktionierender Kernablauf:** Zugewiesenen Helfer (`Jonas Keller`) und freie Slots anzeigen, Diagnosetermin buchen, Doppelbuchung mit HTTP `409` ablehnen.
- **Kalender- & Benachrichtigungsanbindung:**
  - `.ics`-Einladung über `/api/termin-einladung.ics` (`text/calendar`) herunterladbar.
  - Google-OAuth-Endpunkte (`/api/google/calendar/authorize`, `/api/google/calendar/callback`) vorbereitet; ohne Zugangsdaten (`GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`) klare Fehlermeldung (`503`).
  - Lokale Demo-Adapter `IKalenderanbindung` (`DemoKalenderanbindung`) und `ISMSAnbindung` (`DemoSMSAnbindung`) eingebunden.
- **Zugehörige Artefakte:** `src/`, `prototype/`, `docs/08-architektur/integration.md`, `docs/08-architektur/prototyp-reflexion.md`, `docs/08-architektur/stakeholder_demo.md`

### 4.2 Testergebnisse und Status der Akzeptanzkriterien

| Akzeptanzkriterium / Prüfpunkt | Beobachtetes Ergebnis | Status |
| :--- | :--- | :--- |
| Buchung & Konfliktbehandlung (`AK-030-1`, `AK-030-2`) | Freier Slot wird gebucht; zweiter gleichzeitiger Versuch liefert `409` | erfüllt (lokal/In-Memory) |
| Lokaler Lasttest (`ReqMOB-N030`) | 200/200 erfolgreich, p95 = 68,7 ms, 0 × `ECONNRESET` (Wiederholungslauf nach früherem Lauf mit 151/200) | erfüllt (lokal) |
| 4G-Simulation (`AK-N030-1`) | 200/200 erfolgreich, p95 = 189,8 ms, 0 × `ECONNRESET` | erfüllt (simuliert) |
| 200-%-Darstellung (`ReqMOB-N010`) | Desktop, 683×384-Zoom-Ersatz & Mobil ohne horizontalen Überlauf nach CSS-Fix in `prototype/index.html` | erfüllt (Layout) |
| Sternfarbe-Kontrast (`ReqMOB-N010`) | Gemessen 4,38:1 (Ziel ≥ 4,5:1) | nicht erfüllt (CSS-Fix abdunkeln & nachprüfen) |
| Synthetische 65+-Abläufe | 5/5 automatisierte Browser-Durchläufe (~877 ms Ø, inkl. isoliertem Tastaturtest) | nur Technik-Check |
| Echter 65+-Usability-Test (`AK-N020-1` bis `4`) | Keine realen Teilnehmer durchgeführt | **nicht geprüft / offen** |

### 4.3 Was fehlt oder nur simuliert wird
- **In-Memory-Persistenz:** Keine dauerhafte Datenbank; Daten werden beim Server-Neustart zurückgesetzt.
- **SMS-Versand (`F-100`, `UC-07`):** Nur lokal über `DemoSMSAnbindung` simuliert (kein externer SMS-Anbieter).
- **Google-Kalender-OAuth:** Ohne `GOOGLE_CLIENT_ID` und `GOOGLE_CLIENT_SECRET` nicht autorisiert (`503`).
- **Nachgelagerte Features:** Login/Registrierung (`F-010`), Ersatzteilempfehlung (`F-040`/`F-050`), Reparaturtermin (`F-060`) sowie der reale 65+-Usability-Test (`AK-N020-*`).

---

## 5. Durchgängige Nachverfolgbarkeit (Beispielablauf: Diagnosetermin buchen)

1. **Anforderung / Story:** `US3` / `UC-05` / `F-030` (Sabine bucht freien Diagnosetermin bei Jonas)
2. **Modelle:** `Terminverwaltung` / `Terminvergabe` (Review `R1`), `klassendiagramm_update.mmd` (`Termin`, `Reparaturanfrage`) & Soll-Aktivitätsdiagramm (`Soll_Diagnosetermin_PIN.png`)
3. **Planung:** `PB-01`, `PB-02`, `PB-03` (Sprint 1, Release 1.0)
4. **Implementierung:** `ServerMain` + `Terminverwaltung` + `prototype/index.html` + `/api/termin-einladung.ics`
5. **Akzeptanztest:** Buchung + `409`-Konfliktfall + Last-/4G-Simulation (200/200) + 200-%-Prüfung (offen: Sternfarbe `4,38:1` & realer 65+-Test)

---

## 6. Abweichungen zwischen Planung, Modellen und Software

| Bereich | Geplant / Modelliert | Tatsächliche Umsetzung (R1) | Begründung / Nächster Schritt |
| :--- | :--- | :--- | :--- |
| **Datenhaltung** | `Persistenz / Datenbank` (`R2`) | In-Memory im Java-Server | Für den R1-Prototyp ausreichend; dauerhafte DB in späteren Ausbaustufen |
| **Benachrichtigung & Kanäle** | `IBenachrichtigungsdienst` / `Kontaktangabe` im Klassenmodell vs. `SMS-Dienst` im digitalen Komponentendiagramm | `.ics`-Download aktiv, Google-OAuth vorbereitet (`503`), SMS lokal über `DemoSMSAnbindung` simuliert | Keine externen API-Tokens / Zugangsdaten im Projekt; Komponentendiagramm kanaloffen angleichen |
| **Schnittstellennamen** | Skizze (`ITerminplanung`, `IErsatzteilempfehlung`, `IAnfrageverwaltung`) vs. Review/Digital (`Terminverwaltung`, `Terminvergabe`, `Datenspeicherung`) | Im Backend als `Terminverwaltung`, `IKalenderanbindung`, `ISMSAnbindung` umgesetzt | Einheitliches Mapping zwischen Modellen und Code dokumentieren (`PB-05`) |
| **Kontrast & Usability** | ≥ 4,5:1 & realer 65+-Test (`ReqMOB-N010`, `N020`) | Sternfarbe `4,38:1`; 5/5 nur synthetisch | CSS-Anpassung & realer Teilnehmer-Test als offene Punkte in R1 führen |
| **Modell-Stand & Scope** | `klassendiagramm_update.mmd` & Skizze zeigen bereits `Ersatzteilempfehlung`, `REPARATUR`, `Kontaktangabe`; `Soll_Diagnosetermin_update.puml` hat im Titel noch „Ist-Ablauf (angepasst)“ | Prototyp bildet nur den Diagnosetermin (Release 1.0) ab | Titel in `Soll_Diagnosetermin_update.puml` korrigieren; nachgelagerte Features in Release 1.1 (`PB-04 Teil 2`) |
```[cite: 1, 2, 3, 4, 5, 6, 7, 10, 12, 13, 14, 16, 17, 18, 19, 20]

```