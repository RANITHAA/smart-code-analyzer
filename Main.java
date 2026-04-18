import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== AI Code Assistant ===");

        while (true) {
            System.out.println("1. Analyze Code");
            System.out.println("2. Fix Code");
            System.out.println("3. Debug Error");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            System.out.println("\nEnter your code:");
            String code = sc.nextLine();

            CodeAnalyzer analyzer = new CodeAnalyzer();
            CodeFixer fixer = new CodeFixer();

            if (choice == 1) {
                System.out.println("\n--- Analysis ---");
                System.out.println(analyzer.analyze(code));
            } else if (choice == 2) {
                System.out.println("\n--- Fix Suggestions ---");
                System.out.println(fixer.fix(code));
            } else if (choice == 3) {
                System.out.println("\n--- Debug Report ---");
                System.out.println(fixer.debug(code));
            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
