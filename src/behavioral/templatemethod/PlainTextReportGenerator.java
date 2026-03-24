package behavioral.templatemethod;

import java.util.Arrays;

/**
 * CONCRETE CLASS: Plain Text Report Generator (like a terminal/log output)
 * Same algorithm skeleton, different formatting.
 */
public class PlainTextReportGenerator extends ReportGenerator {

    @Override
    protected String[] readData(String[] rawData) {
        return Arrays.stream(rawData).map(String::trim).toArray(String[]::new);
    }

    @Override
    protected String[] processData(String[] rows) {
        return Arrays.stream(rows)
                .filter(r -> !r.isBlank() && !r.startsWith("#"))
                .toArray(String[]::new);
    }

    @Override
    protected String formatHeader(String title) {
        String border = "=".repeat(50);
        return border + "\n" + centerText(title, 50) + "\n" + border;
    }

    @Override
    protected String formatRow(String row) {
        return String.format("  %-3d | %s", rowNumber++, row);
    }

    @Override
    protected String formatFooter(int rowCount) {
        rowNumber = 1;
        return "-".repeat(50) + "\nTotal records: " + rowCount;
    }

    @Override
    protected String getFormatName() {
        return "PlainText";
    }

    private int rowNumber = 1;

    private String centerText(String text, int width) {
        int padding = Math.max(0, (width - text.length()) / 2);
        return " ".repeat(padding) + text;
    }
}
