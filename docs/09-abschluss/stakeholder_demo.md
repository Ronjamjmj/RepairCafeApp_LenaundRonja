# Stakeholder-Demo – Repair-Café-App (Release 1.0 / R1)

- **Dauer:** ca. 5 Minuten
- **Zielgruppe:** Lehrende / Stakeholder
- **Kernnutzen:** Geführte Diagnoseterminbuchung für hilfesuchende Personen (z. B. Sabine Weber) mit Anzeige des zugewiesenen Helfers (Jonas Keller), Konfliktschutz gegen Doppelbuchungen sowie Kalenderexport (`.ics`).

## 1. Live-Ablauf (ca. 5 Minuten)

1. **Java-Backend (In-Memory) starten:**
   - `java -cp /tmp/repair-cafe-oauth ServerMain` starten (keine externe Datenbank für R1 erforderlich).
2. **Browser-Prototyp öffnen:**
   - `../../prototype/index.html` (bzw. `SWE1/prototype_R1/index.html`) im Browser öffnen.
3. **Zugewiesenen Helfer und freie Termine zeigen:**
   - Profil von **Jonas Keller** und verfügbare Diagnoseslots darstellen.
4. **Diagnosetermin buchen:**
   - Einen freien Slot wählen, buchen und die Bestätigung/Statusänderung zeigen.
5. **Konfliktbuchung demonstrieren (`409`):**
   - Zweiten/gleichzeitigen Buchungsversuch auf denselben Slot ausführen und die Ablehnung mit `409` (keine Doppelbuchung) zeigen.
6. **iCal-Einladung herunterladen:**
   - Download über `/api/termin-einladung.ics` (`text/calendar`) vorführen.
7. **Google-Kalender-Button zeigen:**
   - OAuth-Aktion (`/api/google/calendar/authorize` / Callback-Struktur) auslösen und zeigen, dass ohne konfigurierte Zugangsdaten (`GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`) eine klare Fehlermeldung / `503` erscheint.

## 2. Aktueller Prüf- und Integrationsstand

| Prüfbereich | Ergebnis | Einordnung |
| :--- | :--- | :--- |
| **Lokaler Lasttest** | 200/200 erfolgreich, p95 = 68,7 ms, 0 × `ECONNRESET` | Bestanden (Wiederholungslauf) |
| **4G-Simulation** | 200/200 erfolgreich, p95 = 189,8 ms, 0 × `ECONNRESET` | Bestanden |
| **200-%-Darstellung** | Kein horizontaler Überlauf bei 1366 × 768 (Desktop, 683×384-Ersatz & Mobil nach CSS-Anpassung) | Bestanden (Kontrast-/Detailabnahme im Team prüfen) |
| **Synthetische 65+-Sitzungen** | 5/5 Durchläufe erfolgreich (~877 ms Ø, kein Überlauf) | Nur Technik-/Ablaufcheck; **kein** Ersatz für echte 65+-Teilnehmer (`AK-N020-*` bleiben offen) |
| **Kalender & Benachrichtigungen** | `.ics`-Export aktiv; Google-OAuth-Skelett ohne Credentials (`503`); SMS simuliert | Teilweise umgesetzt / Stub |

## 3. Transparente Einschränkungen & offene Punkte

- **Echter 65+-Usability-Test:** Noch nicht mit realen Teilnehmenden durchgeführt (keine Prüfung von fremder Hilfe, Fehlbedienungen oder Kurzinterview; `AK-N020-*` offen).
- **Google-Kalender-OAuth:** Endpunkte und Token-Fluss sind vorbereitet, aber ohne echte Zugangsdaten nicht autorisiert.
- **SMS-Versand:** Weiterhin nur simuliert (kein externer SMS-Anbieter angebunden).
- **Persistenz:** Daten liegen im R1-Prototyp im Speicher (In-Memory).