package io.github.wsgtcyx.pdfzusammenfuegen;

/**
 * Optionen fuer das lokale Zusammenfuegen von PDF-Dateien.
 */
public final class MergeOptions {
  private boolean overwriteExisting;
  private boolean useTempFileMemoryStrategy;

  /**
   * Gibt zurueck, ob eine vorhandene Ausgabedatei ueberschrieben werden darf.
   *
   * @return {@code true}, wenn eine vorhandene Zieldatei ersetzt werden darf
   */
  public boolean isOverwriteExisting() {
    return overwriteExisting;
  }

  /**
   * Aktiviert oder deaktiviert das Ueberschreiben einer vorhandenen Zieldatei.
   *
   * @param overwriteExisting neuer Status fuer das Ueberschreiben
   * @return dieselbe Instanz fuer fluentes Konfigurieren
   */
  public MergeOptions setOverwriteExisting(boolean overwriteExisting) {
    this.overwriteExisting = overwriteExisting;
    return this;
  }

  /**
   * Gibt zurueck, ob PDFBox temp-Dateien statt reinem Hauptspeicher verwenden soll.
   *
   * @return {@code true}, wenn temp-Dateien bevorzugt werden
   */
  public boolean isUseTempFileMemoryStrategy() {
    return useTempFileMemoryStrategy;
  }

  /**
   * Aktiviert oder deaktiviert eine temp-dateibasierte Speicherstrategie.
   *
   * @param useTempFileMemoryStrategy neuer Status fuer die Speicherstrategie
   * @return dieselbe Instanz fuer fluentes Konfigurieren
   */
  public MergeOptions setUseTempFileMemoryStrategy(boolean useTempFileMemoryStrategy) {
    this.useTempFileMemoryStrategy = useTempFileMemoryStrategy;
    return this;
  }
}
