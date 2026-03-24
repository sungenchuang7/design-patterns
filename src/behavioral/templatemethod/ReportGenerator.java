package behavioral.templatemethod;

/**
 * TEMPLATE METHOD PATTERN — Abstract base class: ReportGenerator
 *
 * Defines the SKELETON of the report generation algorithm as a template method.
 * Subclasses override specific steps, but cannot change the overall structure.
 *
 * Template Method = "I define the recipe. You implement some of the
 * ingredients."
 *
 * UML:
 *
 * abstract
 * ReportGenerator
 * ─────────────────────────────────────────────────────────
 * + generateReport(title, data) ← TEMPLATE METHOD (final!)
 * # readData(data): List<String> ← abstract (subclass defines)
 * # processData(rows): List<String> ← abstract (subclass defines)
 * # formatHeader(title): String ← abstract (subclass defines)
 * # formatRow(row): String ← abstract (subclass defines)
 * # formatFooter(rowCount): String ← abstract (subclass defines)
 * # writeOutput(content) ← hook (optional override)
 * △
 * ├── PDFReportGenerator
 * └── HTMLReportGenerator
 *
 * Compare with Strategy:
 * Strategy: "here's the whole algorithm, do it your way"
 * Template Method: "here are the STEPS, fill in only the variable parts"
 */
public abstract class ReportGenerator {

    /**
     * THE TEMPLATE METHOD — final so subclasses cannot change the overall
     * algorithm.
     *
     * Defines the fixed steps:
     * 1. Read data
     * 2. Process/filter data
     * 3. Format and assemble output
     * 4. Write output
     */
    public final String generateReport(String title, String[] rawData) {
        System.out.println("[ReportGenerator] Starting: " + getFormatName() + " report — " + title);

        // Step 1: Read (parse) the raw data
        String[] rows = readData(rawData);
        System.out.println("[ReportGenerator] Read " + rows.length + " rows.");

        // Step 2: Process / filter
        rows = processData(rows);
        System.out.println("[ReportGenerator] After processing: " + rows.length + " rows.");

        // Step 3: Format
        StringBuilder output = new StringBuilder();
        output.append(formatHeader(title)).append("\n");
        for (String row : rows) {
            output.append(formatRow(row)).append("\n");
        }
        output.append(formatFooter(rows.length));

        // Step 4: Write (hook — subclasses can override or accept default)
        String content = output.toString();
        writeOutput(content);

        System.out.println("[ReportGenerator] Done.\n");
        return content;
    }

    // ── Abstract steps — subclasses MUST implement these ──────────────────

    /** Parse/read the raw data into rows */
    protected abstract String[] readData(String[] rawData);

    /** Filter or transform rows (e.g., remove empty lines) */
    protected abstract String[] processData(String[] rows);

    /** Format the report header */
    protected abstract String formatHeader(String title);

    /** Format a single data row */
    protected abstract String formatRow(String row);

    /** Format the report footer with statistics */
    protected abstract String formatFooter(int rowCount);

    /** Return the format name for logging (e.g., "PDF", "HTML") */
    protected abstract String getFormatName();

    // ── Hook — subclasses CAN override, but don't have to ─────────────────

    /**
     * Hook method: by default, prints to console.
     * Override to save to a file, send over the network, etc.
     */
    protected void writeOutput(String content) {
        System.out.println("--- Output Preview (first 200 chars) ---");
        System.out.println(content.substring(0, Math.min(200, content.length())) + "...");
        System.out.println("--- End Preview ---");
    }
}
