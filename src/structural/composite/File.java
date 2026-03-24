package structural.composite;

/**
 * LEAF — File
 *
 * A leaf has no children. It just returns its own name and size.
 * This is the base case in the recursive tree.
 */
public class File implements FileSystemItem {

    private final String name;
    private final long sizeBytes;

    public File(String name, long sizeBytes) {
        this.name = name;
        this.sizeBytes = sizeBytes;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSizeBytes() {
        return sizeBytes;
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s📄 %-30s  %s%n", indent, name, formatSize(sizeBytes));
    }

    private String formatSize(long bytes) {
        if (bytes >= 1_000_000)
            return String.format("%.1f MB", bytes / 1_000_000.0);
        if (bytes >= 1_000)
            return String.format("%.1f KB", bytes / 1_000.0);
        return bytes + " B";
    }
}
