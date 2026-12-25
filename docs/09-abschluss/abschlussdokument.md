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
| Buchung & Konfliktbehandlung (`AK-030-1`, `AK-030-2`) | Java-Selbsttest erfolgreich; HTTP-Buchung eines freien Slots `200`, erneuter Versuch desselben Slots `409` | Lokal/In-Memory geprüft; keine Persistenz über Neustart |
| Lokaler Paralleltest (`ReqMOB-N030`) | 200 parallele `GET /api/termine`: 200/200 erfolgreich, p95 = 139,1 ms, 0 × `ECONNRESET` | Lokaler Endpunkt-Test bestanden; kein vollständiger Seitenlade-/Produktionslasttest |
| Latenz-Simulation (Bezug zu `AK-N030-1`) | 200/200 erfolgreich, 0 × `ECONNRESET`; 100 ms künstliche clientseitige Wartezeit vor jedem Aufruf; HTTP-p95 = 41,8 ms, Client-p95 inkl. Wartezeit = 146,8 ms | Nur lokale Wartezeit-Simulation; keine echte 4G-Verbindung, Netzwerklatenz- oder Bandbreitendrosselung |
| 200-%-Browserzoom (`ReqMOB-N010`) | Desktop 1366×768 mit 200-%-CSS-Zoom, 683×384-Zoom-Ersatz und Mobil 390×844 mit 200-%-CSS-Zoom: kein horizontaler Überlauf | Browser-Layout-Check bestanden; Systemschrift-Skalierung auf Android/iOS nicht geprüft |
| Sternfarbe-Kontrast (`ReqMOB-N010`) | CSS-Farbe `#a46a09`; Browser-CSS-Messung auf Weiß = 4,52:1 (Ziel ≥ 4,5:1) | Kontrastziel für Sternfarbe erfüllt; keine vollständige Kontrastprüfung aller Oberflächenelemente |
| Synthetische Buchungsabläufe | 5/5 automatisierte Browserdurchläufe erfolgreich (~877 ms Ø; Desktop, 200-%-Zoom, Mobil, verzögerter Clientaufruf und isolierte Tastaturbedienung) | Nur technischer Ablaufcheck; keine menschlichen Teilnehmenden |
| Echter 65+-Usability-Test (`AK-N020-1` bis `4`) | Keine realen Teilnehmer durchgeführt | **nicht geprüft / offen** |
| iCal-Einladung | Nach Buchung `GET /api/termin-einladung.ics`: HTTP `200`, `text/calendar`; `VCALENDAR`/`VEVENT`, Start-/Endzeit geprüft; Browserdownload erfolgreich | Lokaler iCal-Export geprüft; kein externer Kalenderdienst |
| Google-OAuth / Kalender | Ohne Credentials: Autorisierungsroute `503`, sichtbarer Browserhinweis; Callback mit ungültigem `state` `400` | Fehlerpfade geprüft; OAuth-Consent, Token-Austausch und echtes Google-Kalenderereignis mangels Credentials nicht verifiziert |
| Kalender-/SMS-Demo-Adapter | Java-Selbsttest und HTTP-Buchung lösen lokale Demo-Protokolle aus | Adapteraufruf lokal geprüft; kein echter SMS-Versand |

**Zusätzliche technische Prüfungen im separaten Docker-Lab (nicht im Team-Repository):**

| Prüfpunkt | Beobachtetes Ergebnis | Status |
| :--- | :--- | :--- |
| Java-Kompilierung im Lab | erfolgreich | bestanden (Lab-Kopie) |
| Workflow-YAML-Syntax | erfolgreich validiert | bestanden (Lab-Kopie) |
| GitHub Actions: Container-Image bauen und nach GHCR veröffentlichen | Build und Push erfolgreich | bestanden (Lab-Kopie) |
| Lokaler Docker-Image-Build | Nicht ausgeführt, da Docker lokal nicht verfügbar war | nicht geprüft |
| Azure-End-to-End: neue Version starten und ausliefern | Ein Deploy-Lauf wurde als erfolgreich angezeigt, aber die Web App zeigte weiterhin die alte Seite; Start der neuen Container-Version nicht bestätigt | nicht verifiziert |

### 4.3 Was fehlt oder nur simuliert wird
- **In-Memory-Persistenz:** Keine dauerhafte Datenbank; Daten werden beim Server-Neustart zurückgesetzt.
- **SMS-Versand (`F-100`, `UC-07`):** Nur lokal über `DemoSMSAnbindung` simuliert (kein externer SMS-Anbieter).
- **Google-Kalender-OAuth:** Autorisierungs-/Callback-Fehlerpfade sind geprüft; ohne `GOOGLE_CLIENT_ID` und `GOOGLE_CLIENT_SECRET` keine Autorisierung (`503`) und kein echter Google-Kalendereintrag.
- **Netzwerk-/Geräteabnahme:** Keine echte 4G-Verbindung und keine Systemschriftprüfung auf Android/iOS; die Latenz- und Zoomprüfungen waren lokale Simulationen.
- **Nachgelagerte Features:** Login/Registrierung (`F-010`), Ersatzteilempfehlung (`F-040`/`F-050`), Reparaturtermin (`F-060`) sowie der reale 65+-Usability-Test (`AK-N020-*`).

---

## 5. Durchgängige Nachverfolgbarkeit (Beispielablauf: Diagnosetermin buchen)

1. **Anforderung / Story:** `US3` / `UC-05` / `F-030` (Sabine bucht freien Diagnosetermin bei Jonas)
2. **Modelle:** `Terminverwaltung` / `Terminvergabe` (Review `R1`), `klassendiagramm_update.mmd` (`Termin`, `Reparaturanfrage`) & Soll-Aktivitätsdiagramm (`Soll_Diagnosetermin_PIN.png`)
3. **Planung:** `PB-01`, `PB-02`, `PB-03` (Sprint 1, Release 1.0)
4. **Implementierung:** `ServerMain` + `Terminverwaltung` + `prototype/index.html` + `/api/termin-einladung.ics`
5. **Akzeptanztest:** Java-/HTTP-Buchung (`200`) + Konflikt (`409`) + lokaler Paralleltest (200/200, p95 139,1 ms) + clientseitige Wartezeit-Simulation (200/200, Client-p95 146,8 ms) + 200-%-Browserzoom ohne horizontalen Überlauf + Sternfarbe-Kontrast `4,52:1` + lokaler iCal-Download (`200`, `text/calendar`). Offen bleiben echter 4G-/Produktionslasttest, Systemschriftprüfung auf Android/iOS, erfolgreicher Google-OAuth mit echten Credentials und realer 65+-Usability-Test.

---

## 6. Abweichungen zwischen Planung, Modellen und Software

| Bereich | Geplant / Modelliert | Tatsächliche Umsetzung (R1) | Begründung / Nächster Schritt |
| :--- | :--- | :--- | :--- |
| **Datenhaltung** | `Persistenz / Datenbank` (`R2`) | In-Memory im Java-Server | Für den R1-Prototyp ausreichend; dauerhafte DB in späteren Ausbaustufen (siehe Abschnitt 7) |
| **Benachrichtigung & Kanäle** | `IBenachrichtigungsdienst` / `Kontaktangabe` im Klassenmodell vs. `SMS-Dienst` im digitalen Komponentendiagramm | `.ics`-Download aktiv, Google-OAuth vorbereitet (`503`), SMS lokal über `DemoSMSAnbindung` simuliert | Keine externen API-Tokens / Zugangsdaten im Projekt; Komponentendiagramm kanaloffen angleichen |
| **Schnittstellennamen** | Skizze (`ITerminplanung`, `IErsatzteilempfehlung`, `IAnfrageverwaltung`) vs. Review/Digital (`Terminverwaltung`, `Terminvergabe`, `Datenspeicherung`) | Im Backend als `Terminverwaltung`, `IKalenderanbindung`, `ISMSAnbindung` umgesetzt | Einheitliches Mapping zwischen Modellen und Code dokumentieren (`PB-05`) |
| **Kontrast & Usability** | ≥ 4,5:1, Systemschriftprüfung & realer 65+-Test (`ReqMOB-N010`, `N020`) | Sternfarbe `#a46a09`: 4,52:1 auf Weiß; 5/5 nur synthetische Browserläufe | Sternkontrast erfüllt; Systemschriftprüfung auf Geräten und realen Teilnehmer-Test als offene Punkte in R1 führen |
| **Modell-Stand & Scope** | `klassendiagramm_update.mmd` & Skizze zeigen bereits `Ersatzteilempfehlung`, `REPARATUR`, `Kontaktangabe`; `Soll_Diagnosetermin_update.puml` hat im Titel noch „Ist-Ablauf (angepasst)“ | Prototyp bildet nur den Diagnosetermin (Release 1.0) ab | Titel in `Soll_Diagnosetermin_update.puml` korrigieren; nachgelagerte Features in Release 1.1 (`PB-04 Teil 2`) |

---

## 7. Zielarchitektur, Deployment und Architekturentscheidung (Aufgabe 9)

### 7.1 Zielarchitektur (Komponenten und Schnittstellen)
Aufbauend auf dem Release-1.0-Stand (Browser-Prototyp `index.html`, Java-Backend, In-Memory-Haltung, iCal-Export, OAuth-Skelette mit `503`-Fallback sowie lokale Demo-Adapter für SMS/Kalender) trennt die Zielarchitektur Präsentation, zustandslose Fachlogik, persistente Datenhaltung und externe Integrationen:

- **Clients:** Responsive Web-Clients (Desktop, Tablet, Smartphone) über HTTPS; statische Auslieferung entkoppelt von der API.
- **Backend (Java-Container):**
  - *API- & Konfigurationsschicht:* Validierung, Fehlerbilder (inkl. `409` bei Buchungskonflikten und `503` bei fehlenden OAuth-Credentials).
  - *Fachkomponente Terminbuchung:* Slot-Prüfung, atomare Reservierung, Statusübergang auf *„Diagnosetermin vereinbart“*.
  - *iCal-Modul:* Erzeugung von `.ics`-Dateien (`text/calendar`).
  - *Adapter-/Port-Schicht:* Kapselung von Google OAuth, Kalender- und SMS-Anbindung (lokale Demo-/Null-Adapter im Testbetrieb).
- **Datenhaltung:** Relationale Datenbank für Termine, Anfragen, Helferzuordnungen und Audit-Logs; optionaler Kurzzeit-Cache/Lock für hohe Gleichzeitigkeit.
- **Externe Dienste:** Google OAuth/OIDC, externe Kalender-APIs und SMS-Gateway (im Lehr-/Demobetrieb mit fiktiven Daten bzw. Stubs).

### 7.2 Ziel-Deployment und Betrieb
- **Gemeinsam vs. getrennt:**
  - *Getrennt betrieben:* Datenbank (inkl. Backups) und Backend-Container laufen getrennt, damit Deployments und Skalierung unabhängig bleiben.
  - *Gemeinsam verpackt:* Die Java-Fachkomponenten (API, Buchung, iCal, Ports) laufen als ein modularer Container (Modular Monolith), um Betriebs- und Netzwerkkomplexität gering zu halten.
- **Internetzugriff der Clients:** Clients verbinden sich über TLS/HTTPS gegen ein Reverse-Proxy-/Ingress-Gateway (Rate Limiting, Security Headers, Routing); interne Kommunikation zwischen Gateway, Backend und DB erfolgt im privaten Netz.
- **Dauerhafte Datenspeicherung:** In der relationalen Datenbank mit automatisierten Snapshots und getrennten Test-/Demo-Umgebungen (keine Produktivdaten, keine Secrets im Image).

### 7.3 Architekturentscheidung & Qualitätsanforderung
- **Entscheidung:** *Modularer Java-Container (Modular Monolith) + externe relationale Datenbank* anstelle einer Microservices-Zerlegung oder Beibehaltung der In-Memory-Haltung.
- **Begründung (Skalierbarkeit & Änderbarkeit):** Für viele gleichzeitige Zugriffe reicht horizontales Skalieren zustandsloser Backend-Instanzen bei zentraler DB-Transaktionssicherheit (verhindert Doppelbuchungen). Gleichzeitig bleiben fachliche Grenzen (Buchung, iCal, Adapter) im Code sauber trennbar, ohne verteilte Transaktionen und hohen Betriebsaufwand für ein kleines Team.
- **Nächster Entwicklungsschritt:** Einführung eines Repository-Interfaces mit persistenter DB-Migration (Flyway/Liquibase) inklusive pessimistischer/optimistischer Nebenläufigkeitskontrolle auf dem Slot-Buchungspfad sowie ein automatisierter Container-Smoke-Test (`PORT`-Binding, Health-Check, `409`-Konflikt, `.ics`-Export).