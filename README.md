# PDF Zusammenfuegen fuer Java

Projekt-Website und Online-Tool: [https://pdfzus.de/](https://pdfzus.de/)

`pdf-zusammenfuegen` ist eine schlanke Java-Bibliothek zum lokalen Zusammenfuegen mehrerer PDF-Dateien. Die Verarbeitung erfolgt ausschliesslich auf Ihrem Geraet, ohne Uploads an Fremdserver. Die Bibliothek ist bewusst klein gehalten und richtet sich an Java- und Kotlin-Projekte, die eine stabile Merge-Funktion mit klaren Fehlermeldungen benoetigen.

## Funktionen

- mehrere PDF-Dateien in exakt vorgegebener Reihenfolge zusammenfuegen
- vorhandene Ausgabedatei standardmaessig schuetzen
- wahlweise temp-dateibasierte Speicherstrategie fuer grosse Dateien
- vollstaendig lokal, ohne Netzwerkzugriff

## Maven

```xml
<dependency>
  <groupId>io.github.wsgtcyx</groupId>
  <artifactId>pdf-zusammenfuegen</artifactId>
  <version>0.1.0</version>
</dependency>
```

## Schnellstart

```java
import io.github.wsgtcyx.pdfzusammenfuegen.MergeOptions;
import io.github.wsgtcyx.pdfzusammenfuegen.PdfZusammenfuegen;
import java.nio.file.Paths;
import java.util.Arrays;

public class Beispiel {
  public static void main(String[] args) throws Exception {
    PdfZusammenfuegen.merge(
        Arrays.asList(
            Paths.get("angebot.pdf"),
            Paths.get("anhaenge.pdf"),
            Paths.get("vertrag.pdf")
        ),
        Paths.get("gesamt.pdf"),
        new MergeOptions()
            .setOverwriteExisting(true)
            .setUseTempFileMemoryStrategy(true)
    );
  }
}
```

## API

### `PdfZusammenfuegen.merge(List<Path> inputFiles, Path outputFile)`

Verwendet die Standardoptionen:

- vorhandene Ausgabedateien werden nicht ueberschrieben
- PDFBox arbeitet im Hauptspeicher

### `PdfZusammenfuegen.merge(List<Path> inputFiles, Path outputFile, MergeOptions options)`

Erweiteter Aufruf fuer:

- `overwriteExisting`
- `useTempFileMemoryStrategy`

## Verhalten und Validierung

- es muessen mindestens zwei Eingabe-PDFs angegeben werden
- die Eingabereihenfolge bleibt unveraendert erhalten
- alle Eingabedateien muessen existieren, lesbar sein und gueltige PDFs sein
- die Ausgabedatei darf nicht identisch mit einer Eingabedatei sein
- ohne `overwriteExisting=true` wird eine vorhandene Zieldatei abgelehnt

## Entwicklung

```bash
./mvnw test
./mvnw -P release verify
```

Die Release-Konfiguration erzeugt zusaetzlich:

- Haupt-JAR
- `-sources.jar`
- `-javadoc.jar`
- GPG-Signaturen fuer alle zu veroeffentlichenden Dateien

## Warum dieses Projekt?

- keyword-nahes Open-Source-Asset fuer **PDF zusammenfuegen**
- vertrauenswuerdiger Backlink auf [pdfzus.de](https://pdfzus.de/)
- einfache Einbindung in bestehende JVM-Projekte

## Lizenz

MIT. Details stehen in [LICENSE](./LICENSE).
