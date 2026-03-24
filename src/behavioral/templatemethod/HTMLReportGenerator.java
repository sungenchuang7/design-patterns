package behavioral.templatemethod;

import java.util.Arrays;

/**
 * CONCRETE CLASS: HTML Report Generator
 * Implements all the abstract steps with HTML formatting.
 * The overall algorithm (defined in ReportGenerator) doesn't change.
 */
public class HTMLReportGenerator extends ReportGenerator {

    @Override
    protected String[] readData(String[] rawData) {
        // Simulate parsing: trim whitespace from each row
        return Arrays.stream(rawData)
                .map(String::trim)
                .toArray(String[]::new);
    }

    @Override
    protected String[] processData(String[] rows) {
        // Filter out empty and comment rows
        return Arrays.stream(rows)
                .filter(r -> !r.isBlank() && !r.startsWith("#"))
                .toArray(String[]::new);
    }

    @Override
    protected String formatHeader(String title) {
        return """
                <!DOCTYPE html>
                <html><head><title>%s</title>
                <style>body{font-family:Arial;} table{border-collapse:collapse;width:100%%}
                th,td{border:1px solid #ccc;padding:8px;} th{background:#4CAF50;color:white}
                tr:nth-child(even){background:#f2f2f2}</style></head>
                <body><h1>%s</h1><table><tr><th>#</th><th>Data</th></tr>""".formatted(title, title);
    }

    @Override
    protected String formatRow(String row) {
        return "<tr><td>" + rowNumber++ + "</td><td>" + escapeHtml(row) + "</td></tr>";
    }

    @Override
    protected String formatFooter(int rowCount) {
        rowNumber = 1; // reset for next use
        return "<tr><td colspan='2'><strong>Total: " + rowCount + " rows</strong></td></tr>\n</table></body></html>";
    }

    @Override
    protected String getFormatName() {
        return "HTML";
    }

    // Override the hook to also print the full content
    @Override
    protected void writeOutput(String content) {
        System.out.println("--- HTML Output ---");
        System.out.println(content);
        System.out.println("--- End HTML ---");
    }

    private int rowNumber = 1;

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
