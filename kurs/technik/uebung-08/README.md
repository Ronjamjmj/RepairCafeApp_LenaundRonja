# Lokaler Java-HTTP-Start für Übung 8

Für den Standardweg genügen das vorhandene IntelliJ-Modul `SWE1` mit `src/`, ein installiertes JDK mit dem Modul `jdk.httpserver` und der Browser. Der Browser ist der Client. HTTP-Adapter und fachliche Komponenten sind logische Teile desselben Java-Serverprozesses. Dieser Weg funktioniert auch ohne Copilot.

## Übernehmen und anschließen

1. Starten Sie `Main.java`, um Ihren Java-Ablauf wie bisher in der Konsole anzusehen. Für den Server legen Sie eine eigene Startklasse an.
2. Prüfen Sie vorhandene Dateien und Klassennamen. Kopieren Sie [`SWE1LocalHttpServer.java`](SWE1LocalHttpServer.java) gezielt nach `src/` in das gewählte Package, ohne eigene Dateien zu ersetzen. Wenn Ihr Team Packages verwendet, ergänzen Sie die passende `package`-Zeile und legen Sie die Datei im passenden Unterordner ab. Verwenden Sie bei Bedarf Imports. Für Klassen im Default-Package können beide Serverdateien direkt unter `src/` liegen.
3. Erstellen Sie Ihre eigene `ServerMain.java`. Erzeugen Sie dort einmal die konkrete Implementierung Ihrer fachlichen Schnittstelle und halten Sie sie in einer Variable vom Interface-Typ. Registrieren Sie Ihre Handler mit `route` und rufen Sie dann `start()` auf. Ein Handler liest die vereinbarten Felder, ruft die Java-Operation über das Interface auf und übersetzt das Ergebnis in HTTP-Status und Antworttext. Soll Zustand zwischen Anfragen erhalten bleiben, verwenden die Handler dieselbe Instanz. Beim Serverstopp gehen Daten im Speicher verloren.
4. Binden Sie nur die gewählte Interaktion in `prototype/` an. Rufen Sie die HTTP-API aus JavaScript über relative URLs wie `/api/echo` auf. JavaScript übergibt Eingaben und zeigt Ergebnisse an. Die fachlichen Regeln werden in Java ausgeführt.

Zum Ausprobieren können Sie die folgenden Routen in der `main`-Methode Ihrer `ServerMain` eintragen. Die Methode kann `throws IOException` oder `throws java.io.IOException` deklarieren. Für Ihren Ablauf ersetzen Sie die Beispielantworten durch Aufrufe Ihres Interfaces.

```java
SWE1LocalHttpServer server = new SWE1LocalHttpServer();
server.route("GET", "/api/ping",
        fields -> new SWE1LocalHttpServer.Reply(200, "bereit"));
server.route("POST", "/api/echo", fields -> {
    String text = fields.get("text");
    if (text == null || text.isBlank()) {
        return new SWE1LocalHttpServer.Reply(400, "Text fehlt.");
    }
    return new SWE1LocalHttpServer.Reply(200, text);
});
server.start();
```

## Start und Stopp

**IntelliJ.** Öffnen Sie den Repository-Ordner wie in [Übung 4](../../uebung-04.md#intellij-idea-standardweg). Wählen Sie unter **Project Structure → Project → SDK** das installierte JDK. Starten Sie `ServerMain.main()` über das grüne Dreieck. Prüfen Sie in **Run → Edit Configurations**, dass die neue Application-Konfiguration das Modul `SWE1` und als **Working directory** den obersten Ordner Ihres Team-Repositorys (`$PROJECT_DIR$`) verwendet. Mit **SWE1 Main** starten Sie weiterhin `Main.java`. Stoppen Sie den Server über das rote Quadrat im Run-Fenster.

**Terminal unter macOS, Linux oder Git Bash.** Führen Sie die Befehle in der Repository-Wurzel aus. Die Kompilierung schließt vorhandene Packages unter `src/` ein.

```bash
java -version
javac -version
mkdir -p out/uebung-08
find src -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 --add-modules jdk.httpserver -d out/uebung-08
java --add-modules jdk.httpserver -cp out/uebung-08 ServerMain
```

Starten Sie erst nach erfolgreicher Kompilierung. Hat Ihre Startklasse ein Package, verwenden Sie im letzten Befehl ihren vollständigen Namen, z. B. `team.web.ServerMain`. Stoppen Sie mit **Strg+C**.

Öffnen Sie bei laufendem Server [http://127.0.0.1:8080/](http://127.0.0.1:8080/). Die Startseite ist `prototype/index.html`. Mit den Beispielrouten liefert [`/api/ping`](http://127.0.0.1:8080/api/ping) den Text `bereit`. Copilot ist für diese Schritte optional.

## HTTP-Vertrag und Browseraufruf

Vereinbaren Sie je Route Methode, Pfad, Felder, Antwort und Status für Erfolg und Fehler. Verwenden Sie **GET** für Abfragen, bei Bedarf mit URL-kodierten Query-Feldern. Verwenden Sie **POST** für Änderungen, mit Feldern im Anfragekörper als `application/x-www-form-urlencoded` in UTF-8. Die Antworten sind `text/plain; charset=UTF-8`. Die fachliche Zuordnung von Status und Fehlertext legt Ihr Team fest.

| Methode und Pfad | Felder | Status und Text im Technikbeispiel |
| --- | --- | --- |
| `GET /api/ping` | keine | `200`: `bereit` |
| `POST /api/echo` | `text` im Formular | `200`: Eingabetext, `400`: Text fehlt |

Der Browser setzt beim Senden von `URLSearchParams` den passenden Content-Type. Binden Sie einen solchen Aufruf an Ihre Schaltfläche. `ausgabe` ist hier ein vorhandenes HTML-Element.

```javascript
async function echo(text, ausgabe) {
    try {
        const response = await fetch('/api/echo', {
            method: 'POST',
            body: new URLSearchParams({ text })
        });
        const antwort = await response.text();
        ausgabe.textContent = response.ok ? antwort : `Fehler (${response.status}): ${antwort}`;
    } catch (error) {
        ausgabe.textContent = 'Der lokale Server ist nicht erreichbar.';
    }
}
```

Formulare und GET-Parameter sind auf 4096 Bytes in URL-Kodierung begrenzt. Jedes Feld kommt höchstens einmal vor. Der Baustein meldet ungültige Formulardaten mit `400`, unbekannte Pfade mit `404`, falsche Methoden mit `405`, zu große Formulare oder Query-Daten mit `413` bzw. `414` und einen unpassenden POST-Content-Type mit `415`. Nutzen Sie ausschließlich Beispieldaten ohne echte personenbezogene Daten.

## Fehlerdiagnose

- **Port 8080 belegt.** Stoppen Sie Ihren früheren Serverlauf oder klären Sie, welches Programm den Port verwendet. Starten Sie danach erneut.
- **Startseite fehlt.** Prüfen Sie Arbeitsverzeichnis und `prototype/index.html`. Der Server liefert nur HTML, CSS, JavaScript und unterstützte Bilddateien innerhalb von `prototype/` aus.
- **Aufruf schlägt fehl.** Öffnen Sie den Netzwerk-Tab des Browsers. Prüfen Sie dort Methode, Pfad, Status und Antwort sowie die Java-Konsole. Verwenden Sie die angegebene Adresse mit `127.0.0.1` und Port `8080`, damit Seite und API dieselbe Origin haben.
- **JDK oder Package wird nicht gefunden.** Prüfen Sie Project SDK, Sources Root, Package-Ordner und die vollständige Startklasse. In einer eigenen Modulkonfiguration mit `module-info.java` braucht Ihr Modul `requires jdk.httpserver;`. Der Kursstandard verwendet den Klassenpfad und benötigt diese Datei nicht.
