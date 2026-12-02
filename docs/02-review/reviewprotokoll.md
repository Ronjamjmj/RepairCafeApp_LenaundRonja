# Modell-Review Übung 5

## Prüfumfang

- Klassendiagramm: `docs/04-klassendiagramm/klassendiagramm.png`
- Komponentendiagramm: `docs/05-komponentenmodell/komponentendiagramm.png`
- Ausgangscommit: `b84f7a5150306fe95a8cdb51b177fa5fe470e289`
- Modellstand, Commit-Blob und Arbeitsdatei stimmen für beide Diagramme überein.
- Keine vorgemerkten Änderungen an den beiden Bilddateien.
- Fachliche Quellen wurden für die erste Review-Runde nicht zusätzlich benötigt.
- Die Texte des Klassendiagramms sind auf dem bereitgestellten Bild stellenweise klein; sichtbare Komponenten und Schnittstellen des Komponentendiagramms sind auswertbar.

## Kategorien

- **Tatsächliches Modellierungsproblem:** Eine aus dem Diagramm belegbare UML- oder Konsistenzabweichung.
- **Mögliches fachliches Missverständnis:** Eine Stelle, deren fachliche Verantwortlichkeit oder Datenabgrenzung zunächst mehrdeutig erschien.
- **Offene Entscheidung:** Eine Abgrenzung, die das Team durch eine begründete Antwort festlegt.
- **Begründbare Alternative:** Eine fachlich vertretbare Modellierungsvariante.

Für das sichtbare Komponentendiagramm wurde kein zusätzlicher tatsächlicher Modellierungsproblem festgestellt. Die folgenden drei Punkte wurden besprochen; die Antworten und Entscheidungen sind in der Tabelle festgehalten.

| ID | Modellstelle | Befund und Kategorie | Reviewfrage | Antwort des Teams | Entscheidung und Begründung | Änderung |
|---|---|---|---|---|---|---|
| R1 | Schnittstelle `Terminvergabe` und Komponente `Terminverwaltung` | **Offene Entscheidung**: Die Bereitstellungs- und Nutzungsrichtung war zunächst zu begründen. **Begründbare Alternative**: Der Dienstzugriff hätte auch anders abgegrenzt werden können. | Welche Komponente verlangt die angebotene Schnittstelle `Terminvergabe`, und stellt `Terminverwaltung` sie bereit oder nutzt sie eine andere Komponente? | `Terminverwaltung` stellt `Terminvergabe` bereit und bietet Buchen, Verwalten und Absagen sowie Abfragen freier Zeitfenster an. Vor allem `Anfrage-u. Geräteverwaltung` nutzt den Dienst für Diagnose- und Reparaturtermine im Reparaturanfragelauf. | Das Team behält die Abgrenzung bei: Terminverwaltung kapselt Terminlogik; Anfrage-/Geräteverwaltung verwaltet den Anfrage-/Gerätelebenszyklus und baut keine Terminlogik nach. | Keine Modelländerung vorgeschlagen; die vorhandene Ball-and-Socket-Richtung soll in der Abgabe durch die Benennung nachvollziehbar bleiben. |
| R2 | Komponente `Persistenz / Datenbank` | **Mögliches fachliches Missverständnis**: Datenhaltung und fachliche Speicher-/Abruflogik waren zunächst nicht klar getrennt. | Soll diese Komponente nur die Datenhaltung kapseln oder auch fachliche Speicher-/Abruflogik enthalten? Wird eine externe Datenbank separat benötigt? | Die Komponente ist als allgemeine Datenhaltung gemeint. | Das Team entscheidet sich für eine gemeinsame Persistenz-/Datenbank-Komponente ohne zusätzlich benannte externe Datenbank. | Keine Modelländerung vorgeschlagen. |
| R3 | Übergang zwischen `Anfrage-u. Geräteverwaltung`, `Rollen-u. Nutzerverwaltung` und Schnittstellen | **Begründbare Alternative**: Die Verantwortungsgrenzen sind fachlich begründet und könnten mit einer anderen Komponentengranularität ebenfalls vertretbar sein. | Welche Verantwortlichkeiten übernimmt die Anfrage-/Geräteverwaltung selbst, und welche Dienste stellt bzw. nutzt sie über `Rollen-u. Nutzerverwaltung`? | Die Anfrage-/Geräteverwaltung erstellt/verwaltet/filtert Reparaturanfragen, Gerätedaten, Fotos und Empfehlungen; sie nutzt Terminvergabe, Benachrichtigungsversand und Persistenz. Die Rollen-/Nutzerverwaltung verwaltet Konten, Profile, Rollen, Fachgebiete und Skills für Hilfesuchende, Helfer, Technischen Leiter und Mitgründerin. | Das Team behält die getrennten Verantwortungsbereiche bei. Nutzer-/Rollenverwaltung ist unabhängig von der Anfrage-/Geräteverwaltung und stellt zugriffsbegleitende Dienste bereit. | Keine Modelländerung vorgeschlagen. |

## Abschlussentscheidung zu den Diagrammen

- **R1 übernommen:** Der Vorschlag, Terminvergabe als bereitzustellenden Dienst der Terminverwaltung festzulegen, wird bestätigt. Die bestehende Ball-and-Socket-Darstellung bleibt unverändert, da die Begründung fachlich konsistent ist.
- **R2 übernommen:** Die gemeinsame Persistenz-/Datenbank-Komponente bleibt als allgemeine Datenhaltung erhalten. Eine separate externe Datenbank wird bewusst verworfen, weil sie für den beschriebenen Ausschnitt keine zusätzliche fachliche Verantwortung einführt.
- **R3 bewusst verworfen:** Eine stärkere Aufteilung der Anfrage-/Geräteverwaltung oder Rollen-/Nutzerverwaltung wird nicht umgesetzt. Die bestehende Granularität trennt die Verantwortungsbereiche klar genug und eine weitere Zerlegung hätte für den aktuellen Ausschnitt keinen belegbaren Mehrwert.

Da keine tatsächliche UML-Notationsabweichung oder fachlich widersprüchliche Beziehung festgestellt wurde, werden die beiden Diagramme nicht geändert. Das Reviewdokument enthält die begründeten Entscheidungen und wird als eigenständiges Ergebnis gesichert.
