# Test Summary

- Datum: 2026-03-11
- Projekt: `io.github.wsgtcyx:pdf-zusammenfuegen:0.1.0`
- Website: [https://pdfzus.de/](https://pdfzus.de/)

## Erfolgreiche Checks

- `./mvnw test`
- `./mvnw clean package`

## Abgedeckte Tests

- zwei minimale PDFs werden erfolgreich zusammengefuegt
- Reihenfolge von drei PDFs bleibt exakt erhalten
- vorhandene Ausgabedatei wird ohne Overwrite-Flag abgelehnt
- weniger als zwei Eingabedateien werden abgelehnt
- fehlende Eingabedatei wird mit klarer Fehlermeldung abgelehnt

## Release-Status

- `./mvnw -P release verify` wurde bis zum Signatur-Schritt ausgefuehrt
- aktueller Blocker: kein default secret key in `gpg`
- Signaturdateien koennen erst nach Import oder Erstellung eines passenden GPG-Schluessels erzeugt werden

## Artefakte in diesem Ordner

- `pdf-zusammenfuegen-0.1.0.jar`
- `pdf-zusammenfuegen-0.1.0-sources.jar`
- `pdf-zusammenfuegen-0.1.0-javadoc.jar`
- `pdf-zusammenfuegen-0.1.0.pom`
- `SHA256SUMS`
