# Test Summary

- Datum: 2026-03-11
- Projekt: `de.pdfzus:pdf-zusammenfuegen:0.1.0`
- Website: [https://pdfzus.de/](https://pdfzus.de/)

## Erfolgreiche Checks

- `./mvnw test`
- `./mvnw clean package`
- `./mvnw -P release verify`
- `./mvnw -P release clean deploy`

## Abgedeckte Tests

- zwei minimale PDFs werden erfolgreich zusammengefuegt
- Reihenfolge von drei PDFs bleibt exakt erhalten
- vorhandene Ausgabedatei wird ohne Overwrite-Flag abgelehnt
- weniger als zwei Eingabedateien werden abgelehnt
- fehlende Eingabedatei wird mit klarer Fehlermeldung abgelehnt

## Release-Status

- erfolgreich in Maven Central veroeffentlicht
- GAV: `de.pdfzus:pdf-zusammenfuegen:0.1.0`
- Central-Pfad: `https://repo1.maven.org/maven2/de/pdfzus/pdf-zusammenfuegen/0.1.0/`
- Deployment-ID: `fbff3446-78a2-4f9c-90a8-77a802a2417e`

## Artefakte in diesem Ordner

- `pdf-zusammenfuegen-0.1.0.jar`
- `pdf-zusammenfuegen-0.1.0.jar.asc`
- `pdf-zusammenfuegen-0.1.0-sources.jar`
- `pdf-zusammenfuegen-0.1.0-sources.jar.asc`
- `pdf-zusammenfuegen-0.1.0-javadoc.jar`
- `pdf-zusammenfuegen-0.1.0-javadoc.jar.asc`
- `pdf-zusammenfuegen-0.1.0.pom`
- `pdf-zusammenfuegen-0.1.0.pom.asc`
- `SHA256SUMS`
- `central-bundle.zip`
