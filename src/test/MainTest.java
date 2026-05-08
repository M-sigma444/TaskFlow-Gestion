public class MainTest {
    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║   TASKFLOW — TOUS LES TESTS      ║");
        System.out.println("╚══════════════════════════════════╝\n");

        // 1. Models
        System.out.println(">>> Lancement TestModels...");
        TestModels.main(args);
        System.out.println();

        // 2. Patterns
        System.out.println(">>> Lancement TestPatterns...");
        TestPatterns.main(args);
        System.out.println();

        // 3. Services
        System.out.println(">>> Lancement TestServices...");
        TestServices.main(args);
        System.out.println();

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║   TOUS LES TESTS PASSES ✅       ║");
        System.out.println("╚══════════════════════════════════╝");
    }
}