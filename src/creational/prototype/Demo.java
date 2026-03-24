package creational.prototype;

/**
 * PROTOTYPE PATTERN — Demo
 *
 * Demonstrates cloning documents from a template registry,
 * and proves that clones are independent (deep copy).
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       PROTOTYPE PATTERN DEMO         ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // 1. Set up the template registry (done once at app startup)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Setting up template registry ──");
        DocumentRegistry registry = new DocumentRegistry();

        Document meetingTemplate = new Document(
                "Meeting Minutes — [Date]",
                "Attendees:\n- \n\nAgenda:\n1. \n\nAction Items:\n- ",
                "System",
                "meeting-minutes").addMetadata("department", "General")
                .addMetadata("classification", "Internal");

        Document technicalSpecTemplate = new Document(
                "Technical Specification — [Feature Name]",
                "## Overview\n\n## Requirements\n\n## Design\n\n## Risks\n",
                "System",
                "tech-spec").addMetadata("department", "Engineering")
                .addMetadata("review-required", "true");

        registry.register("meeting-minutes", meetingTemplate);
        registry.register("tech-spec", technicalSpecTemplate);
        registry.listTemplates();

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 2. Users create documents from templates (each gets a fresh clone)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Alice creates a meeting minutes document ──");
        Document aliceDoc = registry.getTemplate("meeting-minutes")
                .withTitle("Q1 Planning — March 16, 2026")
                .withAuthor("alice@company.com")
                .addMetadata("department", "Product");
        System.out.println(aliceDoc);

        System.out.println();

        System.out.println("── Bob creates a separate meeting minutes document ──");
        Document bobDoc = registry.getTemplate("meeting-minutes")
                .withTitle("Engineering Sync — March 16, 2026")
                .withAuthor("bob@company.com")
                .addMetadata("department", "Engineering");
        System.out.println(bobDoc);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 3. DEEP COPY PROOF: modifying Alice's clone doesn't affect Bob's
        // or the original template
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Deep copy independence check ──");

        System.out.println("Alice's department: " + aliceDoc.getMetadata().get("department"));
        System.out.println("Bob's department:   " + bobDoc.getMetadata().get("department"));

        // Verify the original template is untouched
        Document freshTemplate = registry.getTemplate("meeting-minutes");
        System.out.println("Template's department (should be 'General'): "
                + freshTemplate.getMetadata().get("department"));

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 4. Reference check: clones are different objects from the template
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Reference checks ──");
        Document clone1 = registry.getTemplate("meeting-minutes");
        Document clone2 = registry.getTemplate("meeting-minutes");
        System.out.println("clone1 == clone2: " + (clone1 == clone2)); // false: different objects
        System.out.println("clone1.equals(clone2): " + clone1.equals(clone2)); // false: different references
        System.out.println("clone1.getMetadata() == clone2.getMetadata(): "
                + (clone1.getMetadata() == clone2.getMetadata())); // false: deep copy ✅
    }
}
