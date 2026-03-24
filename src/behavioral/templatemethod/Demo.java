package behavioral.templatemethod;

/**
 * TEMPLATE METHOD PATTERN — Demo
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     TEMPLATE METHOD PATTERN DEMO         ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // Input data (raw, with blanks and comments)
        String[] salesData = {
                "# Q1 Sales Report",
                "Alice:   $125,000",
                "Bob:     $98,500",
                "",
                "Charlie: $210,000",
                "# Bob is on leave",
                "Diana:   $155,750",
                "Eve:     $87,300",
                ""
        };

        // ─────────────────────────────────────────────────────────────────
        // Same generateReport() call — completely different output format
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Plain Text Report ──");
        ReportGenerator textReport = new PlainTextReportGenerator();
        String textOutput = textReport.generateReport("Q1 Sales Report 2026", salesData);
        System.out.println(textOutput);

        System.out.println("\n── HTML Report ──");
        ReportGenerator htmlReport = new HTMLReportGenerator();
        htmlReport.generateReport("Q1 Sales Report 2026", salesData);

        System.out.println();
        System.out.println("Same generateReport() call → different formats.");
        System.out.println("The template (read → process → format → write) never changes. ✅");
    }
}
