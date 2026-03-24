package creational.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * PROTOTYPE REGISTRY
 *
 * Stores pre-configured prototype objects by name.
 * Clients request a copy by name — they never see the original prototype.
 *
 * This is even more powerful than just using clone() directly because:
 * - Templates are set up once and registered
 * - Clients just say "give me a copy of the 'meeting-minutes' template"
 * - The registry isolates clients from how templates are stored/created
 */
public class DocumentRegistry {

    private Map<String, Document> templates = new HashMap<>();

    /** Register a template. The registry stores it as a prototype. */
    public void register(String name, Document template) {
        templates.put(name, template);
        System.out.println("Template registered: '" + name + "'");
    }

    /**
     * Get an independent clone of the named template.
     * 
     * @throws IllegalArgumentException if the template name is not found
     */
    public Document getTemplate(String name) {
        Document template = templates.get(name);
        if (template == null) {
            throw new IllegalArgumentException("No template registered with name: " + name);
        }
        return template.clone(); // always returns a fresh copy, never the original
    }

    public void listTemplates() {
        System.out.println("Available templates: " + templates.keySet());
    }
}
