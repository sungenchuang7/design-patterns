package structural.composite;

/**
 * COMPONENT INTERFACE — FileSystemItem
 *
 * Both Files (leaves) and Directories (composites) implement this.
 * The power of Composite: client code treats individual files and
 * entire directory trees IDENTICALLY.
 *
 * UML:
 *
 * «interface»
 * FileSystemItem
 * ──────────────────
 * + getName(): String
 * + getSizeBytes(): long
 * + print(indent: String)
 * △
 * ├── File ← leaf (no children)
 * └── Directory ← composite (has children of type FileSystemItem)
 * │ contains 0..* FileSystemItem (both Files and Directories)
 *
 * The key: a Directory can contain other Directories, forming a tree.
 * getSizeBytes() on a Directory recursively sums all children.
 */
public interface FileSystemItem {
    String getName();

    long getSizeBytes();

    void print(String indent);

    default void print() {
        print("");
    }
}
