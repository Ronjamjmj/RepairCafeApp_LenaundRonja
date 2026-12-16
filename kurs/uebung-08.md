Software Engineering 1 · Wintersemester 2026/2027

# Übungsblatt 8 – Softwarearchitektur und Schnittstellen

Prof. Dr. Sebastian Dünnebeil, Hochschule München

Sie verbinden Ihren HTML-Klick-Prototypen aus Übung 7 mit Ihrem Java-Code aus Übung 6. Am Ende können Sie einen kleinen Ablauf aus Ihrem geplanten Release `R1` im Browser benutzen.

## Vorbereitung

1. Öffnen Sie Ihr bestehendes Team-Repository in IntelliJ und arbeiten Sie auf `main`. Eine Person übernimmt die Lehrvorlage, die andere holt danach den gemeinsamen Stand. Sie können dafür die IntelliJ-Oberfläche oder das Terminal nutzen. [Git-Standardweg ab Übung 8](git-teamarbeit.md#ab-übung-8-gemeinsam-auf-main)
2. Sprechen Sie ab, wer anfängt. Bei jedem Wechsel holt die nächste Person vor der Bearbeitung den aktuellen Stand vom Team-Repository. [Arbeitsstand holen und übergeben](git-teamarbeit.md#arbeitsstand-holen-und-übergeben)
3. Öffnen Sie `prototype/index.html` im Browser. Starten Sie außerdem Ihre bisherige `Main.java` in IntelliJ, um den vorhandenen Java-Ablauf zu sehen. [Java-Start in IntelliJ](uebung-04.md#intellij-idea-standardweg)

## Aufgabe 1 – Komponenten und Schnittstellen entwerfen (ohne KI)

1. **Einen Ablauf auswählen.** Suchen Sie in Ihrem Release-Plan aus Übung 7 einen kleinen Ablauf aus `R1`, der zu Ihrem vorhandenen Java-Code passt. Was macht eine Person im Browser und was soll daraufhin passieren? Notieren Sie den Ablauf, die zugehörigen Backlog-Items und Akzeptanzkriterien in einer neuen Datei `docs/08-architektur/integration.md`.
2. **Die beteiligten Teile skizzieren.** Nehmen Sie Ihr Komponentendiagramm aus Übung 5 zur Hand. Zeichnen Sie für den gewählten Ablauf einen Kasten für die Browser-Oberfläche und je einen für die beteiligten Java-Komponenten. Schreiben Sie in jeden Kasten, wofür er zuständig ist. Ordnen Sie die vorhandenen Java-Klassen den passenden Kästen zu.
3. **Die Verbindungen einzeichnen.** Verbinden Sie die Kästen, die zusammenarbeiten. Schreiben Sie an jede Verbindung, wer etwas anfragt und wer es anbietet. Begründen Sie mit einem Prinzip aus der Vorlesung, warum Sie zwei Aufgaben auf verschiedene Teile verteilt haben. Speichern Sie die Skizze unter `docs/08-architektur/`, zum Beispiel als `architekturskizze.png`.
4. **Anfrage und Antwort für den Browser beschreiben.** Schreiben Sie in `integration.md`, welche Daten der Browser an den Server sendet und was der Server antwortet.
5. **Die fachliche Methode beschreiben.** Ergänzen Sie in `integration.md` den Namen der Methode im Java-Interface, die Eingabewerte und den Rückgabewert. Halten Sie fest, wie die Methode einen Fehler meldet. Die Absprachen aus den beiden letzten Schritten bilden Ihren Schnittstellenvertrag.

**Commit 1 – Eigener Entwurf.** Sichern Sie Ihre Skizze und `integration.md` in einem Commit und pushen Sie zu `origin`, also zu Ihrem Team-Repository. Erst nach diesem Commit darf Copilot Ihren Entwurf für den Codeauftrag verwenden. [Commit und Push](git-teamarbeit.md#arbeitsstand-holen-und-übergeben)

## Aufgabe 2 – Java-Komponenten weiterentwickeln (Copilot erlaubt)

Arbeiten Sie mit Ihren vorhandenen Klassen unter `src/`. Setzen Sie mindestens eine fachliche Schnittstelle als Java-`interface` um. Im Interface steht, welche Methode die Komponente anbietet. Eine konkrete Klasse führt die Methode aus. Rufen Sie die Methode in `Main.java` über eine Variable auf, deren Typ das Interface ist. Ein passendes vorhandenes Interface können Sie weiterverwenden.

Starten Sie im IDE-Terminal `copilot`. Setzen Sie Ihre Angaben ein und wählen Sie die Dateien mit `@` und Tab aus.

```text
Setze [R1-Item und Ablauf] nur in src/ um. Nutze den vorhandenen Code,
[@Architekturskizze], @docs/08-architektur/integration.md und [@relevante Anforderungen].
Implementiere unser Java-Interface und nutze es für einen Beispielaufruf in Main.java.
Erhalte die bisherigen Aufrufe und Fachregeln. Nutze die Java-Standardbibliothek.
```

Starten Sie `Main.java` selbst in IntelliJ. Schauen Sie sich die Ausgabe in der Konsole an. Zeigen Sie einander im Code, wo die Methode aufgerufen wird und welche Klasse sie ausführt.

**Commit 2 – Java-Implementierung.** Committen Sie die Änderungen unter `src/` und pushen Sie zu `origin`.

## Aufgabe 3 – Frontend und Java verbinden (Copilot erlaubt)

Kopieren Sie den bereitgestellten Serverbaustein `SWE1LocalHttpServer.java` nach `src/` und ergänzen Sie Ihre eigene `ServerMain.java`. Passen Sie den gewählten Klick in Ihrem Prototyp unter `prototype/` an. Bei diesem Klick schickt der Browser eine Anfrage an den Server. Anfrage und Antwort laufen über die HTTP-API. Im Server ruft Java die vereinbarte Methode über das Java-Interface auf. [Technische Anleitung mit Startschritten und Beispielen](technik/uebung-08/README.md)

Wenn Sie Copilot verwenden, geben Sie ihm diesen abgegrenzten Auftrag.

```text
Verbinde [Ablauf] im Browser über ServerMain.java mit unserem Java-Interface [Name].
Nutze @docs/08-architektur/integration.md und @kurs/technik/uebung-08/README.md.
Ändere nur src/ und prototype/. Zeige die Serverantwort im Browser an.
Erhalte Oberfläche, Fachregeln und die bisherigen Aufrufe in Main.java.
```

1. Starten Sie `ServerMain.java` in IntelliJ. Das Arbeitsverzeichnis ist der oberste Ordner Ihres Team-Repositorys. [Server starten und stoppen](technik/uebung-08/README.md#start-und-stopp)
2. Öffnen Sie [http://127.0.0.1:8080/](http://127.0.0.1:8080/) im Browser. Probieren Sie Ihren Ablauf aus und zeigen Sie sich gegenseitig, wo die Serverantwort in der Oberfläche erscheint.
3. Ergänzen Sie in `integration.md`, wie Sie die Anwendung starten und welche Schritte der Prototyp weiterhin nur simuliert. Daten im Speicher genügen für diesen Ablauf.

## Abschluss – Architektur erklären und Ergebnisse sichern (ohne KI)

Verfolgen Sie gemeinsam einen Klick anhand Ihrer Skizze. Wo sendet der Browser die HTTP-Anfrage? Wo verwendet der Server das Java-Interface? Zeigen Sie, welche Teile im Browser und welche im selben Java-Prozess laufen. Besprechen Sie, wo Sie die Oberfläche oder eine fachliche Regel ändern würden und welche Entscheidungen aus Ihrer Skizze im Code sichtbar sind.

Notieren Sie zwei begründete Erkenntnisse in `integration.md`. Halten Sie fest, welche vereinbarten Funktionen Ihr Ausschnitt bereits zeigt und welche noch offen sind.

**Commit 3 – Integrierte Anwendung.** Committen Sie `src/`, `prototype/` und die ergänzte `integration.md`. Pushen Sie zu `origin`. Das zweite Teammitglied holt den Stand, startet den Server und probiert den Ablauf selbst im Browser aus.

Entwurf und fachliche Entscheidungen liegen bei Ihnen. Technische Hilfe bei Start- und Programmfehlern ist erlaubt. Das Soll-Aktivitätsdiagramm aus Übung 6 bleibt außerhalb des KI-Kontexts.
