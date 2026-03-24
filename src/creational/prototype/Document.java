package creational.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * PROTOTYPE PATTERN — Document Template System
 *
 * Scenario: A document editor has a library of template documents.
 * When a user creates a "new document from template", we clone the
 * template rather than re-constructing from scratch.
 *
 * This is especially valuable when:
 * - Object creation is expensive (DB query, network call, heavy computation)
 * - You want to create many objects with the same base configuration
 * - The object's exact class is unknown at compile time
 *
 * KEY CONCEPT — Shallow vs Deep Copy:
 * Shallow copy: copies primitive fields + object references (same nested
 * objects)
 * Deep copy: copies everything recursively (independent nested objects)
 *
 * For mutable fields (like the metadata HashMap here), you MUST deep copy,
 * otherwise all clones share the same HashMap and changing one affects all!
 */
public class Document implements Cloneable {

    private String title;
    private String content;
    private String author;
    private String templateName;
    private Map<String, String> metadata; // mutable — must deep copy!

    public Document(String title, String content, String author, String templateName) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.templateName = templateName;
        this.metadata = new HashMap<>();
    }

    /**
     * Clone this document — returns an independent copy.
     *
     * IMPORTANT: We override clone() to do a DEEP copy of the metadata map.
     * If we used Object.clone() alone (shallow copy), all clones would share
     * the same metadata map instance, causing subtle bugs.
     */
    @Override
    public Document clone() {
        try {
            Document copy = (Document) super.clone(); // copies all primitives and references
            copy.metadata = new HashMap<>(this.metadata); // deep copy the mutable map
            return copy;
        } catch (CloneNotSupportedException e) {
            // Can't happen because we implement Cloneable, but Java requires handling it
            throw new AssertionError("Clone failed — should never reach here", e);
        }
    }

    // ── Fluent setters for customizing the clone ──────────────────────────

    public Document withTitle(String title) {
        this.title = title;
        return this;
    }

    public Document withContent(String content) {
        this.content = content;
        return this;
    }

    public Document withAuthor(String author) {
        this.author = author;
        return this;
    }

    public Document addMetadata(String key, String value) {
        this.metadata.put(key, value);
        return this;
    }

    // ── Getters ───────────────────────────────────────────────────────────

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getAuthor() {
        return author;
    }

    public String getTemplateName() {
        return templateName;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    @Override
    public String toString() {
        return String.format(
                "Document {\n  title='%s',\n  author='%s',\n  template='%s',\n  metadata=%s\n  content='%s...'\n}",
                title, author, templateName, metadata, content.substring(0, Math.min(50, content.length())));
    }
}
