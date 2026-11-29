# Template-Prüfung

Geprüft am 29. November 2026 gegen Cerberus TS `0ff1816` (API 2.0), JDK 21.

- Eigenständiger Build mit `./gradlew clean build` und aktiver SHA-256-Abhängigkeitsprüfung: sechs JUnit-Tests erfolgreich. Kein Framework-Checkout und keine TeamSpeak-Zugangsdaten nötig.
- Das gebaute JAR wurde im echten Framework-Webinterface hochgeladen und ohne Neustart aktiviert. Die lokale Testinstanz verwendet einen simulierten TeamSpeak-Query-Server und greift auf keinen produktiven Server zu.
- Plugin-API mit Token zugänglich, ohne Token gesperrt; ein Lesetoken kann das Plugin nicht deaktivieren.
- Eigene Plugin-Seite mit tatsächlichen API-Daten; geprüft bei 1440, 768, 390 und 320 Pixel Breite. Keine Browserfehler.
- Konsolenbefehle: `example` → `Hallo CONSOLE!`, `ex "Kotlin Welt"` → `Hallo Kotlin Welt!`, ungültige Argumente → Usage.
- Betreiber-Konfiguration geändert, `example-reload` ausgeführt, danach `example Cerberus` → `Willkommen Cerberus.`.
- Deaktivierung entfernt API und Navigation. Erneute Aktivierung stellt beides wieder her und erhält die Betreiber-Konfiguration. Löschen entfernt das Plugin, erhält aber sein Datenverzeichnis.

Die elf Browserprüfungen sind in [integration-validation.json](integration-validation.json) festgehalten. Die wiederholbaren Command-/Paketprüfungen liegen unter `src/test/kotlin`; die Browserprüfung nutzt das separate lokale Test-Harness des Frameworks. Der GitHub-Workflow führt die eigenständigen Builds zusätzlich auf Linux und Windows aus.
