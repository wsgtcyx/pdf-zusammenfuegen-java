package io.github.wsgtcyx.pdfzusammenfuegen;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.pdmodel.PDDocument;

/**
 * Hilfsmethoden zum lokalen Zusammenfuegen von PDF-Dateien.
 */
public final class PdfZusammenfuegen {
  private PdfZusammenfuegen() {
  }

  /**
   * Fuegt mehrere PDF-Dateien mit Standardoptionen zusammen.
   *
   * @param inputFiles Eingabedateien in der gewuenschten Zielreihenfolge
   * @param outputFile Zieldatei fuer das Ergebnis
   * @throws IOException bei Lese-, Schreib- oder Validierungsfehlern
   */
  public static void merge(List<Path> inputFiles, Path outputFile) throws IOException {
    merge(inputFiles, outputFile, new MergeOptions());
  }

  /**
   * Fuegt mehrere PDF-Dateien mit expliziten Optionen zusammen.
   *
   * @param inputFiles Eingabedateien in der gewuenschten Zielreihenfolge
   * @param outputFile Zieldatei fuer das Ergebnis
   * @param options Merge-Optionen fuer Ueberschreiben und Speicherstrategie
   * @throws IOException bei Lese-, Schreib- oder Validierungsfehlern
   */
  public static void merge(List<Path> inputFiles, Path outputFile, MergeOptions options) throws IOException {
    requireAtLeastTwoInputs(inputFiles);

    if (outputFile == null) {
      throw new IllegalArgumentException("Die Ausgabedatei darf nicht null sein.");
    }
    if (options == null) {
      throw new IllegalArgumentException("Die Merge-Optionen duerfen nicht null sein.");
    }

    Path normalizedOutput = outputFile.toAbsolutePath().normalize();
    prepareOutput(normalizedOutput, options.isOverwriteExisting());

    PDFMergerUtility merger = new PDFMergerUtility();
    merger.setDestinationFileName(normalizedOutput.toString());

    for (Path inputFile : inputFiles) {
      Path normalizedInput = validateInputFile(inputFile);
      if (normalizedInput.equals(normalizedOutput)) {
        throw new IllegalArgumentException("Die Ausgabedatei darf nicht mit einer Eingabedatei identisch sein: " + normalizedOutput);
      }
      merger.addSource(normalizedInput.toFile());
    }

    MemoryUsageSetting memoryUsageSetting = options.isUseTempFileMemoryStrategy()
        ? MemoryUsageSetting.setupTempFileOnly()
        : MemoryUsageSetting.setupMainMemoryOnly();

    merger.mergeDocuments(memoryUsageSetting);
  }

  private static void requireAtLeastTwoInputs(List<Path> inputFiles) {
    if (inputFiles == null || inputFiles.size() < 2) {
      throw new IllegalArgumentException("Zum Zusammenfuegen werden mindestens zwei PDF-Dateien benoetigt.");
    }
  }

  private static Path validateInputFile(Path inputFile) throws IOException {
    if (inputFile == null) {
      throw new IllegalArgumentException("Eingabedateien duerfen nicht null sein.");
    }

    Path normalizedInput = inputFile.toAbsolutePath().normalize();
    if (!Files.exists(normalizedInput) || !Files.isRegularFile(normalizedInput)) {
      throw new IOException("Eingabedatei wurde nicht gefunden: " + normalizedInput);
    }
    if (!Files.isReadable(normalizedInput)) {
      throw new IOException("Eingabedatei ist nicht lesbar: " + normalizedInput);
    }

    String fileName = normalizedInput.getFileName().toString().toLowerCase(Locale.ROOT);
    if (!fileName.endsWith(".pdf")) {
      throw new IOException("Die Datei hat keine .pdf-Endung: " + normalizedInput);
    }

    try (PDDocument ignored = PDDocument.load(normalizedInput.toFile())) {
      return normalizedInput;
    } catch (IOException exception) {
      throw new IOException("Die Datei ist kein gueltiges PDF: " + normalizedInput, exception);
    }
  }

  private static void prepareOutput(Path outputFile, boolean overwriteExisting) throws IOException {
    Path parent = outputFile.getParent();
    if (parent != null) {
      Files.createDirectories(parent);
    }

    if (Files.exists(outputFile)) {
      if (!overwriteExisting) {
        throw new FileAlreadyExistsException("Die Zieldatei existiert bereits: " + outputFile);
      }
      Files.delete(outputFile);
    }
  }
}
