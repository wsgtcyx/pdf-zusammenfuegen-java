package io.github.wsgtcyx.pdfzusammenfuegen;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class PdfZusammenfuegenTest {
  @TempDir
  Path tempDir;

  @Test
  void mergesTwoMinimalPdfs() throws Exception {
    Path first = createPdf("eins.pdf", "Erste Datei");
    Path second = createPdf("zwei.pdf", "Zweite Datei");
    Path output = tempDir.resolve("merged.pdf");

    PdfZusammenfuegen.merge(Arrays.asList(first, second), output);

    try (PDDocument merged = PDDocument.load(output.toFile())) {
      assertEquals(2, merged.getNumberOfPages());
    }
  }

  @Test
  void preservesInputOrderAcrossThreePdfs() throws Exception {
    Path first = createPdf("a.pdf", "Alpha");
    Path second = createPdf("b.pdf", "Beta");
    Path third = createPdf("c.pdf", "Gamma");
    Path output = tempDir.resolve("ordered.pdf");

    PdfZusammenfuegen.merge(
        Arrays.asList(first, second, third),
        output,
        new MergeOptions().setUseTempFileMemoryStrategy(true)
    );

    try (PDDocument merged = PDDocument.load(output.toFile())) {
      assertEquals("Alpha", extractPageText(merged, 1));
      assertEquals("Beta", extractPageText(merged, 2));
      assertEquals("Gamma", extractPageText(merged, 3));
    }
  }

  @Test
  void rejectsExistingOutputWithoutOverwriteFlag() throws Exception {
    Path first = createPdf("first.pdf", "A");
    Path second = createPdf("second.pdf", "B");
    Path output = tempDir.resolve("existing.pdf");
    Files.write(output, new byte[] {1, 2, 3});

    FileAlreadyExistsException exception = assertThrows(
        FileAlreadyExistsException.class,
        () -> PdfZusammenfuegen.merge(Arrays.asList(first, second), output)
    );

    assertTrue(exception.getMessage().contains("existing.pdf"));
  }

  @Test
  void rejectsLessThanTwoInputFiles() throws Exception {
    Path first = createPdf("only.pdf", "Allein");
    Path output = tempDir.resolve("single.pdf");

    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> PdfZusammenfuegen.merge(Arrays.asList(first), output)
    );

    assertTrue(exception.getMessage().contains("mindestens zwei"));
  }

  @Test
  void rejectsMissingInputFile() {
    Path missing = tempDir.resolve("missing.pdf");
    Path second = tempDir.resolve("other.pdf");
    Path output = tempDir.resolve("out.pdf");

    IOException exception = assertThrows(
        IOException.class,
        () -> PdfZusammenfuegen.merge(Arrays.asList(missing, second), output)
    );

    assertTrue(exception.getMessage().contains("wurde nicht gefunden"));
  }

  private Path createPdf(String filename, String text) throws IOException {
    Path file = tempDir.resolve(filename);

    try (PDDocument document = new PDDocument()) {
      PDPage page = new PDPage();
      document.addPage(page);

      try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA, 12);
        contentStream.newLineAtOffset(72, 720);
        contentStream.showText(text);
        contentStream.endText();
      }

      document.save(file.toFile());
    }

    return file;
  }

  private String extractPageText(PDDocument document, int pageNumber) throws IOException {
    PDFTextStripper stripper = new PDFTextStripper();
    stripper.setStartPage(pageNumber);
    stripper.setEndPage(pageNumber);
    return stripper.getText(document).trim();
  }
}
