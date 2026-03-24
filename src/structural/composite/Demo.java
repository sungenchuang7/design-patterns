package structural.composite;

/**
 * COMPOSITE PATTERN — Demo
 *
 * Builds a realistic file system tree and demonstrates that the
 * same operations (print, getSizeBytes) work uniformly on files
 * and directories of any nesting depth.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       COMPOSITE PATTERN DEMO         ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────
        // Build the file system tree
        // ─────────────────────────────────────────────────────────────────

        // Leaf files
        File readme = new File("README.md", 2_400);
        File gitignore = new File(".gitignore", 850);
        File pomXml = new File("pom.xml", 5_200);

        // src/main/java files
        File mainClass = new File("Main.java", 8_500);
        File appService = new File("AppService.java", 14_200);

        // src/test files
        File appTest = new File("AppServiceTest.java", 9_800);

        // resources
        File appConfig = new File("application.yml", 3_100);
        File logConfig = new File("logback.xml", 1_800);

        // target (build output)
        File jar = new File("myapp-1.0.jar", 24_500_000);

        // Build the directory structure
        Directory resources = new Directory("resources")
                .add(appConfig)
                .add(logConfig);

        Directory javaMain = new Directory("java")
                .add(mainClass)
                .add(appService);

        Directory javaTest = new Directory("java")
                .add(appTest);

        Directory main = new Directory("main")
                .add(javaMain)
                .add(resources);

        Directory test = new Directory("test")
                .add(javaTest);

        Directory src = new Directory("src")
                .add(main)
                .add(test);

        Directory target = new Directory("target")
                .add(jar);

        // Root of the project
        Directory project = new Directory("my-java-project")
                .add(readme)
                .add(gitignore)
                .add(pomXml)
                .add(src)
                .add(target);

        // ─────────────────────────────────────────────────────────────────
        // Print the full tree — same call on root, no special logic needed
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Full directory tree ──");
        project.print();

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Print just the src/ subtree — same operation, different root
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── src/ subtree only ──");
        src.print();

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Total sizes — recursive calculation, uniform API for file or dir
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Size calculations ──");
        System.out.printf("README.md size:   %,d bytes%n", readme.getSizeBytes());
        System.out.printf("src/ total size:  %,d bytes%n", src.getSizeBytes());
        System.out.printf("target/ total:    %,d bytes%n", target.getSizeBytes());
        System.out.printf("Entire project:   %,d bytes%n", project.getSizeBytes());

        System.out.println();
        System.out.println("Same getSizeBytes() call works on a File and a Directory. ✅");
    }
}
