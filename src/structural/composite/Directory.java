package structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * COMPOSITE — Directory
 *
 * A directory contains children — which can be Files OR other Directories.
 * getSizeBytes() recursively sums all children (the composite operation).
 * print() recursively prints the tree (increasing indent per level).
 *
 * The client calls getSizeBytes() on a root Directory — it doesn't care
 * if the tree is 1 level deep or 100 levels deep. The recursion handles it.
 */
public class Directory implements FileSystemItem {

    private final String name;
    private final List<FileSystemItem> children = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    /** Add a child (File or Directory — doesn't matter!) */
    public Directory add(FileSystemItem item) {
        children.add(item);
        return this; // fluent for chaining
    }

    /** Remove a child by name */
    public void remove(String name) {
        children.removeIf(item -> item.getName().equals(name));
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Recursively sums the size of all children.
     * This is the composite power: we call the exact same method on
     * children that we call on this directory. Java's polymorphism
     * routes to each item's correct implementation.
     */
    @Override
    public long getSizeBytes() {
        return children.stream()
                .mapToLong(FileSystemItem::getSizeBytes)
                .sum();
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s📁 %-30s  %s%n", indent, name + "/", formatSize(getSizeBytes()));
        for (FileSystemItem child : children) {
            child.print(indent + "   "); // recurse with deeper indent
        }
    }

    private String formatSize(long bytes) {
        if (bytes >= 1_000_000_000)
            return String.format("%.1f GB", bytes / 1_000_000_000.0);
        if (bytes >= 1_000_000)
            return String.format("%.1f MB", bytes / 1_000_000.0);
        if (bytes >= 1_000)
            return String.format("%.1f KB", bytes / 1_000.0);
        return bytes + " B";
    }
}
