# Git-Teamarbeit – von der Lehrvorlage zum Team-Repository

Ab Übung 8 können Sie Git über die IntelliJ-Oberfläche oder im Terminal bedienen. Für Terminalbefehle öffnen Sie das normale IDE-Terminal im Ordner Ihres Team-Repositorys. Commit und Push führen Sie selbst aus. Wenn Sie zum ersten Mal zu zweit mit Git arbeiten, beginnen Sie mit der [einmaligen Einrichtung](#einmalige-einrichtung).

## Ab Übung 8 gemeinsam auf main

Sie arbeiten abwechselnd auf `main`. Das ist der gemeinsame Branch, also die gemeinsame Versionslinie Ihres Teams. Wer übernimmt, holt zuerst den aktuellen Stand. Wer fertig ist, erstellt einen Commit, pusht ihn und gibt der anderen Person Bescheid.

Ein **Remote** ist eine in Git gespeicherte Verbindung zu einem anderen Repository. Sie hat einen Namen und eine Adresse.

| Git-Begriff | Was bedeutet das für Sie? |
|---|---|
| `origin` | Die Adresse Ihres Team-Repositorys auf GitHub. Von dort holen Sie den Teamstand und dorthin pushen Sie. |
| `vorlage` | Die Adresse der Lehrvorlage `HMFK07/Uebung3_SWE1`. Von dort holen Sie Kursupdates. |
| Pull | Holt die Commits vom Team-Repository in Ihre lokale Arbeitskopie. |
| Commit | Speichert die ausgewählten Änderungen mit einer kurzen Nachricht in der lokalen Git-Historie. |
| Push | Überträgt Ihre lokalen Commits zu GitHub. Pushen Sie ausschließlich zu `origin`. |

### Lehrvorlage einmal übernehmen

Eine Person übernimmt das Kursupdate für beide. Vergewissern Sie sich vorher, dass `origin` auf Ihr Team-Repository und `vorlage` auf die Lehrvorlage zeigt. In IntelliJ finden Sie die Adressen unter **Git → Manage Remotes**. Im Terminal zeigt `git remote -v` die Adressen an. [Bestehendes Team-Repository](#bestehendes-team-repository)

**Liegt Ihre Arbeit aus Übung 7 noch auf einem Übungsbranch?** Bewahren Sie den Branch und alle lokalen Änderungen auf. Schauen Sie mit der Lehrperson, was auf `main` fehlt. Die Lehrperson hilft Ihnen, die fertigen Änderungen für Planung, Code und Prototyp auf `main` zu übernehmen. Pushen Sie den gemeinsamen Stand zu `origin` und übernehmen Sie danach das Kursupdate.

Wenn Sie die gemeinsame IntelliJ-Konfiguration zum ersten Mal übernehmen, sichern Sie vorher Ihre eigenen lokalen Einstellungen außerhalb des Repositorys. Dazu gehören die Ordner `.idea/` und `.run/` und Ihre eigenen `.iml`-Dateien.

Beginnen Sie mit einer Arbeitskopie ohne offene Änderungen. In IntelliJ sehen Sie offene Dateien im Fenster **Commit**, im Terminal zeigt sie `git status`. Gibt es offene Änderungen oder noch nicht gepushte Commits, klären Sie gemeinsam, zu welchem Arbeitsstand sie gehören.

#### Kursupdate über IntelliJ

1. Wechseln Sie bei Bedarf auf Ihren lokalen Branch `main` und holen Sie den Teamstand. [Pull über IntelliJ](#übergabe-über-intellij)
2. Wählen Sie **Git → Fetch**. Damit lädt IntelliJ auch den aktuellen Stand von `vorlage` herunter. Ihre Arbeitsdateien ändern sich dadurch noch nicht.
3. Öffnen Sie **Git → Branches**. Wählen Sie unter **Remote Branches** den Eintrag `vorlage/main` und die Aktion **Merge 'vorlage/main' into 'main'**. Damit übernehmen Sie die Kursdateien in Ihren lokalen Branch `main`. [IntelliJ-Hilfe zum Merge](https://www.jetbrains.com/help/idea/apply-changes-from-one-branch-to-another.html#merge-branches)

#### Kursupdate im Terminal

Führen Sie die Befehle einzeln aus. `fetch` lädt die Kursänderungen von `vorlage` herunter. `merge` übernimmt sie in Ihre lokale Arbeitskopie auf `main`.

```bash
git switch main
git pull --ff-only origin main
git fetch vorlage
git merge --no-edit vorlage/main
```

Nach dem Kursupdate kontrollieren Sie in IntelliJ, ob Ihre Ergebnisse und die neuen Kursdateien da sind. Pushen Sie den Stand über **Git → Push** mit dem Ziel `origin/main` oder im Terminal mit `git push origin main`. Die zweite Person holt diesen Stand per Pull.

### Arbeitsstand holen und übergeben

Bei einer Übergabe gilt für beide Wege die gleiche Reihenfolge. Die nächste Person beginnt mit einem Pull. Klären Sie vorher, was mit offenen Änderungen in Ihrer Arbeitskopie passieren soll. Wer seine Arbeit fertig hat, sieht die geänderten Dateien durch, erstellt einen Commit und pusht ihn. Bei Übung 8 entstehen drei Commits für Entwurf, Java-Implementierung und integrierte Anwendung. [Übungsblatt 8](uebung-08.md)

#### Übergabe über IntelliJ

1. **Lokale Arbeitskopie ansehen.** Prüfen Sie im Fenster **Commit**, ob noch offene Änderungen vorliegen. Falls nötig, wechseln Sie über **Git → Branches → Local Branches → main → Checkout** zum lokalen Branch `main`.
2. **Teamstand per Pull holen.** Öffnen Sie **Git → Pull**. Wählen Sie `origin` und `main`. Aktivieren Sie unter **Modify options** die Option `--ff-only` und klicken Sie auf **Pull**. Damit hält Git an, falls Ihr lokaler Stand und der Teamstand unterschiedliche neue Commits enthalten. [IntelliJ-Hilfe zum Pull](https://www.jetbrains.com/help/idea/sync-with-a-remote-repository.html#pull)
3. **Nach der Bearbeitung committen.** Öffnen Sie das Fenster **Commit**. Wählen Sie die Dateien aus, die zu Ihrem Arbeitsschritt gehören, und sehen Sie die Änderungen durch. Schreiben Sie eine kurze Nachricht, zum Beispiel „Entwurf für Übung 8“, und klicken Sie **Commit**.
4. **Commit pushen.** Öffnen Sie **Git → Push**. Prüfen Sie, ob das Ziel `origin/main` lautet, und klicken Sie **Push**. Geben Sie der anderen Person nach erfolgreichem Push Bescheid. [IntelliJ-Hilfe zu Commit und Push](https://www.jetbrains.com/help/idea/commit-and-push-changes.html)

#### Übergabe im Terminal

**Vor der Bearbeitung einen Pull ausführen.** Prüfen Sie mit `git status`, ob offene Änderungen vorliegen. Wechseln Sie bei Bedarf mit `git switch main` auf `main`. Holen Sie den Teamstand mit `git pull --ff-only origin main`.

**Dateien auswählen, committen und pushen.**

1. Sehen Sie mit `git status --short` nach, welche Dateien geändert wurden.
2. Wählen Sie die Dateien für den Commit mit `git add` aus, zum Beispiel mit `git add docs/08-architektur/integration.md`. Sehen Sie mit `git diff --cached` nach, was in den Commit kommt. Öffnen Sie Bilder zur Kontrolle in IntelliJ.
3. Speichern Sie mit `git commit -m "Entwurf fuer Uebung 8"`. Verwenden Sie für die nächsten Commits eine Nachricht, die zum jeweiligen Arbeitsschritt passt. Pushen Sie mit `git push origin main` und geben Sie der anderen Person nach erfolgreichem Push Bescheid.

**Bei Konflikten oder Fehlermeldungen anhalten.** Das gilt auch, wenn Git einen Pull oder Push ablehnt. Lassen Sie alle Dateien wie sie sind. Zeigen Sie die Meldung sowie die betroffenen Dateien oder die Ausgabe von `git status` der Lehrperson. Verwenden Sie keinen Force-Push, keinen Reset und kein ungeprüftes Überschreiben.

## Begriffe und Ziele

| Begriff | Bedeutung |
|---|---|
| `clone` | Erstellt eine lokale Arbeitskopie samt Git-Historie und Verbindung zum Quell-Repository. |
| `branch` | Benannte Entwicklungslinie. Ein Übungsbranch hält die laufende Arbeit zunächst von `main` getrennt. `git switch -c` legt ihn an und wechselt dorthin. |
| `add` | Merkt ausgewählte Änderungen für den nächsten Commit vor (Staging). |
| `commit` | Speichert den vorgemerkten Stand mit einer Nachricht lokal in der Historie. |
| `push` | Überträgt lokale Commits und den Branch zum angegebenen Remote. |
| `fetch` | Holt neue Commits vom Remote, ohne die eigenen Dateien mit ihnen zusammenzuführen. |
| `merge` | Führt eine andere Entwicklungslinie mit dem aktuellen Branch zusammen; dabei können Konflikte entstehen. |
| `pull` | Holt Änderungen und integriert sie. `--ff-only` erlaubt dabei nur ein einfaches Vorrücken ohne neuen Merge-Commit und stoppt bei auseinanderlaufender Historie. |
| Pull Request (PR) | Bitte auf GitHub, einen Branch nach Review in einen Zielbranch zu übernehmen; noch kein Merge. |

Ein Remote ist eine benannte Repository-Adresse. Nach der Einrichtung gilt auf beiden Computern:

- `origin` → Ihr eigenes Team-Repository: dorthin pushen Sie.
- `vorlage` → `https://github.com/HMFK07/Uebung3_SWE1.git`: von dort holen Sie Kursaktualisierungen.

Pushen Sie **ausschließlich zu `origin`**, nachdem Sie dessen Adresse geprüft haben. Der Kurs pflegt `README.md`, `AGENTS.md`, `.github/`, `.agents/skills/`, `kurs/` und die portable IntelliJ-Konfiguration (`SWE1.iml`, `.idea/modules.xml`, `.run/Main.run.xml`). Ihre Ergebnisse liegen in `docs/`, `src/` und `../prototype_R1`. Ausgangsvisionen unter `docs/` sind einmaliges Startmaterial. Für Übung 7 liefert die Lehrvorlage unter `docs/07-agile-planung/` und `../prototype_R1` nur leere `.gitkeep`-Dateien. Die Ergebnisdateien legt Ihr Team an und pflegt sie auch nach späteren Kursaktualisierungen selbst. Kopieren Sie bei Kursaktualisierungen keine Verzeichnisse pauschal über Ihre Ergebnisse.

## Einmalige Einrichtung

### 1. Vorhandenen Klon verwenden oder von ZIP wechseln

Wenn Sie bereits mit Git geklont haben, öffnen Sie diesen Ordner und prüfen Sie:

```bash
git status
git branch --show-current
git remote -v
```

Erwartet werden ein Git-Repository, der Branch `main` und zunächst die Lehrvorlage als `origin`. Bei anderen Branches, bereits eingerichteten Team-Remotes oder unklarer Historie lesen Sie zuerst den Abschnitt „Bestehendes Team-Repository“. Benennen Sie keinen Remote blind um.

**Bei bisheriger ZIP-Nutzung:** Bewahren Sie den bisherigen Ordner als Sicherung auf. Klonen Sie die Lehrvorlage in einen neuen, noch nicht vorhandenen Ordner:

```bash
git clone https://github.com/HMFK07/Uebung3_SWE1.git SWE1-Team
cd SWE1-Team
```

Kopieren Sie nur Ihre selbst erstellten oder selbst bearbeiteten Dokumente aus dem alten Ordner in die passenden Unterordner von `docs/`. Übertragen Sie keine versteckten Git-Daten und ersetzen Sie keine Kursdateien aus dem ZIP. Prüfen Sie auch Ihre umbenannte Vision und bewusst entfernte Alternativvisionen. Vergleichen Sie die Dateien, bevor Sie die Sicherung später aufgeben. Ein ZIP besitzt keine Git-Historie; starten Sie damit kein unabhängiges `git init` für diesen Ablauf.

### 2. Eigene Ergebnisse lokal committen

Legen Sie die bisherigen Anforderungen, Reviews und Modelle unter `docs/` ab. Prüfen Sie den Zustand und merken Sie nur Ihre Ergebnisdateien vor:

```bash
git status
git add docs/
git diff --cached --stat
git diff --cached
git commit -m "Eigene Ergebnisse aus Uebung 3 gesichert"
git status
```

`git add docs/` erfasst auch Änderungen und Löschungen in diesem Ordner. Verwenden Sie bei Bedarf einzelne Dateipfade. Kontrollieren Sie **alle** vorgemerkten Dateien; bereits anderweitig vorgemerkte Dateien würden ebenfalls committet. Binärdateien wie PNG und PDF öffnen Sie zur Prüfung zusätzlich in der IDE. Falls Git Name und E-Mail verlangt, konfigurieren Sie Ihre eigene Identität wie in der Lehrveranstaltung eingerichtet; holen Sie bei Problemen technische Hilfe.

Sind alle Ergebnisse bereits committet, ist kein leerer weiterer Commit nötig. Ein Commit speichert nur lokal. Für die nächsten Schritte muss der Arbeitsbaum sauber sein (keine offenen, vorgemerkten oder unversionierten Arbeitsdateien).

### 3. Leeres Team-Repository auf GitHub anlegen

Nur eine Person legt auf GitHub über **New repository** das Team-Repository an, beispielsweise `SWE1-Fallstudie-Team`, mit der vereinbarten Sichtbarkeit (zum Beispiel Private). Fügen Sie **kein README, keine .gitignore und keine Lizenz** hinzu: Das Ziel muss leer sein, damit Ihre vorhandene Historie hineinpasst. Kopieren Sie dessen HTTPS-Adresse. Besteht bereits ein Team-Repository, legen Sie kein zweites an; folgen Sie dem entsprechenden Abschnitt unten.

### 4. Remotes umstellen und bisherigen Stand hochladen

Ersetzen Sie `DEIN-ACCOUNT/DEIN-REPO` durch Ihr tatsächliches Teamziel. Die Umbenennung ist nur einmal nötig:

```bash
git remote -v
git remote rename origin vorlage
git remote add origin https://github.com/DEIN-ACCOUNT/DEIN-REPO.git
git remote -v
git push -u origin main
```

Kontrollieren Sie **vor dem Push**: `vorlage` zeigt auf `HMFK07/Uebung3_SWE1`, `origin` auf Ihr Team. `-u` setzt für Ihre lokale `main` den Team-Branch als Tracking-Ziel; durch das Umbenennen könnte sie zuvor noch `vorlage/main` verfolgen. Der erste Push kann eine GitHub-Anmeldung erfordern. Bei Ablehnung anhalten, Adresse und Fehlermeldung prüfen, technische Hilfe anfordern; kein Force-Push.

Öffnen Sie Ihr Team-Repository auf GitHub und prüfen Sie, ob Ihre Dokumente und der eigene Commit sichtbar sind.

### 5. Zweites Teammitglied einladen und klonen

Die besitzende Person lädt das zweite Mitglied in den Repository-Einstellungen zur Mitarbeit ein; die Einladung muss angenommen werden. Die zweite Person klont **das Team-Repository**, nicht erneut die Lehrvorlage, in einen neuen Ordner:

```bash
git clone https://github.com/DEIN-ACCOUNT/DEIN-REPO.git SWE1-Team
cd SWE1-Team
git remote add vorlage https://github.com/HMFK07/Uebung3_SWE1.git
git remote -v
git status
```

Remote-Konfigurationen werden nicht mitgeklont. `origin` entsteht beim Klonen automatisch; `vorlage` muss jede Person lokal ergänzen. Kontrollieren Sie gemeinsam die Adressen und die eigenen Dokumente. Bisherige lokale Arbeit der zweiten Person sichern Sie vorab und übertragen nur fehlende eigene Ergebnisse in diesen Team-Klon, ohne vorhandene Ergebnisse zu überschreiben.

### Bestehendes Team-Repository

Verwenden Sie Ihr vorhandenes Team-Repository weiter. Prüfen Sie in **Git → Manage Remotes** oder mit `git remote -v`, ob `origin` darauf zeigt. Fehlt nur `vorlage`, fügen Sie die Adresse in IntelliJ über **+** hinzu. Geben Sie als Namen `vorlage` und als URL `https://github.com/HMFK07/Uebung3_SWE1.git` ein. Im Terminal entspricht das diesem Befehl.

```bash
git remote add vorlage https://github.com/HMFK07/Uebung3_SWE1.git
```

Ist `vorlage` bereits korrekt vorhanden, ist auch dieser Befehl unnötig. Arbeiten Sie im vorhandenen Team-Klon oder klonen Sie das Teamziel in einen neuen Ordner und übertragen Sie fehlende eigene Dokumente kontrolliert wie oben. Bei falschen Adressen, abweichenden Branch-Namen oder unklaren lokalen Commits holen Sie Hilfe, bevor Sie Remotes ändern oder pushen.

Dieser Ablauf setzt voraus, dass die Team-Historie von der Lehrvorlage abstammt. Ein unabhängig per `git init` oder aus einem ZIP angelegtes Repository kann beim Merge „unrelated histories“ melden. **Anhalten und technische Hilfe holen**; weder Historien erzwingen noch studentische Dateien ersetzen. Auch ein versehentlich mit README initialisiertes Ziel erfordert eine Klärung statt eines erzwungenen Pushs.

## Vor jeder Übung: Vorlage übernehmen und Branch anlegen

Dieser Ablauf mit Übungsbranch gilt für die Übungen 4–7. Ab Übung 8 gilt der [gemeinsame Ablauf auf main](#ab-übung-8-gemeinsam-auf-main).

Eine Person koordiniert das Update; die andere pausiert ihre Bearbeitung. Vorherige Übungsbranches sollen nach Review in `main` zusammengeführt sein.

**Bei der ersten Übernahme der IntelliJ-Konfiguration in ein bereits eingerichtetes Teamprojekt:** Sichern Sie Ihre vorhandene lokale `.idea/`-Konfiguration, `.run/` und eigene `.iml`-Dateien außerhalb des Repositorys, bevor Sie aktualisieren. Git kann bisher ignorierte IDE-Dateien durch neu versionierte Vorlagendateien ersetzen. Eine funktionierende eigene Einrichtung soll erhalten bleiben; lassen Sie die Übernahme bei abweichenden Modulen technisch begleiten. Der Kurs liefert keine `Main.java` mit und ersetzt keinen Java-Code. Ihre lokale JDK-Auswahl in `.idea/misc.xml` wird nicht versioniert.

**Vor dem ersten Befehl:** Führen Sie `git status` aus. Nur bei sauberem Arbeitsbaum fortfahren. Speichern Sie offene Arbeit bewusst auf dem dazugehörigen Branch in einem Commit; bei Unsicherheit anhalten und Hilfe holen. `git status` zeigt Probleme nur an und stoppt eine eingefügte Befehlsfolge nicht automatisch. Führen Sie die folgenden Befehle deshalb einzeln aus und prüfen Sie jedes Ergebnis:

```bash
git switch main
git status
git pull --ff-only origin main
git fetch vorlage
git merge --no-edit vorlage/main
git push origin main
```

`pull` übernimmt zunächst den Teamstand. `fetch vorlage` lädt die neue Lehrversion; `merge` integriert sie samt Historie in Ihre `main`. `--no-edit` übernimmt nur die vorgeschlagene Merge-Nachricht; es löst keine Konflikte. Prüfen Sie nach dem Merge mit `git status` und in der IDE, ob Ihre Dokumente und die neuen Kursdateien vorhanden sind, **bevor** Sie pushen.

Bei jedem Fehler stoppen. Insbesondere bei Merge-Konflikten: nicht weiterarbeiten, nicht committen oder pushen und keine Seite pauschal übernehmen. Notieren Sie `git status` und die betroffenen Pfade, lassen Sie alle Arbeitsdateien erhalten und fordern Sie technische Hilfe an. Auch ein von `--ff-only` abgelehnter Pull braucht Klärung. Kein Force-Push, kein `reset --hard` und kein automatisches Überschreiben.

Nach erfolgreichem Push übernimmt die zweite Person bei ebenfalls sauberem Arbeitsbaum:

```bash
git switch main
git status
git pull --ff-only origin main
```

Nur die koordinierende Person legt nun den gemeinsamen neuen Übungsbranch an und pusht ihn:

```bash
git switch -c uebung-04-team
git push -u origin uebung-04-team
```

Die zweite Person holt diesen Branch und wechselt darauf:

```bash
git fetch origin
git switch --track origin/uebung-04-team
```

Diese Erstellung gilt für einen **neuen** Branch. Existiert er lokal schon, verwenden Sie `git switch uebung-04-team` und anschließend `git pull --ff-only origin uebung-04-team`. Für die Übungen 5 bis 7 ersetzen Sie in den Branch-Befehlen `uebung-04-team` durch `uebung-05-team`, `uebung-06-team` bzw. `uebung-07-team`. `-u` beziehungsweise `--track` verbindet den lokalen Übungsbranch mit dem Teamziel.

## Während der Übung: gemeinsamer Branch, abwechselnde Bearbeitung

In den Übungen 4–7 bearbeiten Sie den gemeinsamen Übungsbranch abwechselnd und sprechen die Übergabe ab. Vor der Übernahme holt die nächste Person bei sauberem Arbeitsbaum den aktuellen Stand:

```bash
git switch uebung-04-team
git pull --ff-only origin uebung-04-team
```

Arbeiten Sie eigenständig im Rahmen der jeweiligen KI-Freigabe. In [Übung 4](uebung-04.md) entsteht das erste UML-Modell vollständig ohne KI; erst nach Ihrem eigenen Modellierungs-Commit darf Copilot die beauftragten Klassen schrittweise in Java umsetzen. Sichern und pushen Sie bei jeder Übergabe Ihre geprüften Änderungen. Beispiel für die getrennten Modell- und Code-Schritte:

```bash
git status
git add docs/04-klassendiagramm/
git diff --cached
git commit -m "Eigenes Klassendiagramm fuer Uebung 4"
git push origin uebung-04-team
```

Erst danach Copilot für eine erste lauffähige Java-Version verwenden, Code selbst prüfen und starten. Sichern Sie diesen testbaren Zwischenstand separat; vervollständigen Sie ihn nach Ihrem Review in weiteren Code-Commits. Kennzeichnen Sie im Commit gegebenenfalls den Demo-Stand und seine offenen Punkte. Beispiel:

```bash
git status
git add src/
git diff --cached
git commit -m "Erste lauffaehige Java-Demo mit Copilot geprueft"
git push origin uebung-04-team
```

Prüfen Sie jeweils, dass nur die beabsichtigten Dateien vorgemerkt sind. PNGs müssen Sie zusätzlich öffnen. `.class`-Dateien werden ignoriert. Ein später auf Ihren Auftrag aus geprüftem Code abgeleitetes Ist-Diagramm wird als eigene Datei und in einem weiteren Commit gesichert; das ursprüngliche Modell-PNG bleibt erhalten. Ein Push geht immer an `origin`, nie an `vorlage`. Wird er wegen zwischenzeitlicher Team-Commits abgelehnt, stoppen Sie die parallele Bearbeitung und klären Sie den Stand gemeinsam, bei Bedarf mit technischer Hilfe. Kein erzwungenes Pushen.

Persönliche Branches sind optional für Teams, die diesen Ablauf bereits sicher beherrschen; für diese Übung genügt der gemeinsame Branch mit verabredeten Übergaben.

### Übung 5 – Modellierungs-Commit und Review

Sichern Sie beide eigenständig erstellten Diagramme gemeinsam in einem eigenen Commit und pushen Sie ihn auf den Team-Branch, bevor Sie das KI-Review starten. Die [Befehle für den Modellierungs-Commit](uebung-05.md#vor-dem-ki-review) nutzen beispielhaft `uebung-05-team`. Sichern Sie anschließend das Reviewdokument und gegebenenfalls eigenständige Modellrevisionen in einem weiteren Commit auf demselben Branch. Separate Review- und Revisions-Commits sind ebenfalls möglich. Pushen Sie die neuen Commits zu `origin`.

### Übung 6 – Java-Erweiterung und Ist-Vergleich

Bewahren Sie das eigenständig erstellte Soll-Diagramm für den Vergleich auf. Die Ablage in Git ist freiwillig. Sichern Sie auf Ihrem Übungsbranch nach Aufgabe 2 den selbst getesteten Java-Code und das Implementierungsprotokoll. Ergänzen Sie nach Aufgabe 3 die PlantUML-Datei, das exportierte Bild und die Vergleichsergebnisse in einem weiteren Commit. Pushen Sie Ihre Commits zu `origin` und prüfen Sie die [Abgabe](uebung-06.md#abgabe) im Pull Request.

## Nach der Übung: Pull Request und Review

Dieser Ablauf gilt für die Übungen 4–7.

1. Prüfen Sie auf GitHub im **Team-Repository**, dass alle Arbeit auf dem Übungsbranch liegt. Erstellen Sie einen Pull Request mit Ziel (`base`) `main` und Ihrem gemeinsamen Übungsbranch als Quelle (`compare`).
2. Beschreiben Sie kurz den Ausschnitt und Ihre tatsächlichen Prüfungen. Fordern Sie das andere Teammitglied zum Review auf. Prüfen Sie gemeinsam die Änderungen und die Commit-Liste. Kontrollieren Sie anhand der Anleitung zur jeweiligen Übung, ob die Stände getrennt erkennbar bleiben.
3. Das andere Mitglied prüft vor dem Merge in Übung 4 das PNG, die Passung des Codes und die Ausführbarkeit. In Übung 5 prüft es beide Diagramme und das Reviewdokument. In Übung 6 prüft es den Java-Ablauf mit seinen Tests, das dazugehörige Ist-Modell und den Soll-Ist-Vergleich. In Übung 7 prüft es die Zuordnung der Items zu `R1` und spielt den [Klick-Prototypen](uebung-07.md#mit-copilot-starten) im Browser durch. Erklären Sie sich das Ergebnis ohne KI. Korrekturen erfolgen auf dem Übungsbranch und werden erneut geprüft.
4. Führen Sie den geprüften PR auf GitHub zusammen. Verwenden Sie **Create a merge commit**, damit die getrennten Commits erhalten bleiben. **Kein Squash-Merge.** Ist diese Merge-Art nicht verfügbar oder gibt es Konflikte, holen Sie technische Hilfe statt die Trennung aufzugeben.
5. Beide Personen aktualisieren bei sauberem Arbeitsbaum ihren lokalen Stand:

```bash
git switch main
git pull --ff-only origin main
git status
```

Kontrollieren Sie die Ergebnisdateien auf `main` anhand der Abgabe der jeweiligen Übung. Branches müssen für diesen Ablauf nicht gelöscht werden. Vor der nächsten Übung beginnt wieder die Vorlagen-Aktualisierung.

## Grenzen und technische Prüfung

Ein normaler Merge erhält eigene Dokumente, wenn Änderungen miteinander vereinbar sind, und ergänzt neue Kursdateien. Bei konkurrierenden Änderungen derselben Stelle, binären Diagrammen oder „geändert gegen gelöscht“ ist keine automatische Erhaltung des gewünschten Inhalts garantiert: Git kann einen Konflikt melden, dessen fachliche Auflösung Menschen entscheiden müssen.

Git erzwingt einen sauberen Arbeitsbaum nicht in jedem Fall: Unabhängige lokale Änderungen können einen Merge überstehen; überlappende Änderungen oder unversionierte Dateien an neu belegten Pfaden können ihn blockieren. **Deshalb gilt hier immer die strengere Vorbedingung „sauber“, auch wenn Git technisch fortfahren würde.** Ein lokaler Test mit temporären Repositories prüft Historie und Dateierhalt; er ersetzt keine Prüfung von GitHub-Anmeldung, Einladungen, Berechtigungen, PR-Oberfläche oder Ihrer IDE.
