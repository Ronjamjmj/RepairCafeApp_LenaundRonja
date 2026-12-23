# Stakeholder Demo – Repair-Café-App (Release 1.0 / R1)

**Duration:** ~5 minutes  
**Audience:** Instructor / Stakeholder  
**Core Value:** Guided diagnostic-appointment booking for older/non-technical visitors (e.g., Sabine Weber) with assigned helper context (Jonas Keller) and conflict protection against double bookings.

## Live Walkthrough

1. **Start Java Backend (In-Memory):**
   - Run `java -cp /tmp/repair-cafe-oauth ServerMain` (no external DB required for the R1 slice).
2. **Open Browser Prototype:**
   - Open `prototype/index.html` (or your local `SWE1/prototype_R1/index.html` setup).
3. **Show Assigned Helper & Free Slots:**
   - Present assigned helper **Jonas Keller** (rating/specialty context) and available diagnostic time slots.
4. **Book a Diagnostic Slot:**
   - Select an open slot and confirm the booking; show the updated state/confirmation.
5. **Demonstrate Conflict Handling (409):**
   - Trigger a second/concurrent booking attempt on the same slot and show the `409` conflict response / rejection (no double booking).
6. **Export Calendar Invite (iCal):**
   - Download/show the `.ics` / iCal invite for the booked appointment.
7. **Show Google Calendar OAuth Behavior:**
   - Click the Google Calendar action and demonstrate the explicit error message when OAuth credentials are not configured.

## Transparent Limitations & Open Items

- **SMS reminders:** Simulated only (not sent via an external SMS gateway).
- **Google Calendar OAuth:** Prepared in code, but unauthorized without real credentials.
- **65+ usability testing:** Not yet executed with real participants.
- **4G & load testing:** Simulated/local only (prior local run: 151/200 OK, 49 `ECONNRESET`, p95 = 231 ms; star contrast measured at 4.38:1 vs. ≥ 4.5:1 target).
