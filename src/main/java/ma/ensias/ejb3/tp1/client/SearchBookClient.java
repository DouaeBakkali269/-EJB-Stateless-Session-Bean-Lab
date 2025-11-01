package ma.ensias.ejb3.tp1.client;

import ma.ensias.ejb3.tp1.SearchBookFacade;
import ma.ensias.ejb3.tp1.SearchBookFacadeRemote;

import java.util.List;
import java.util.Scanner;

/**
 * Client application to test the Stateless Session Bean
 *
 * CHANGES FROM ORIGINAL LAB:
 * 1. Simplified approach - direct instantiation instead of JNDI lookup
 *    Reason: Modern applications often use dependency injection or simpler approaches
 *    For a full J2EE container, you would still use JNDI lookup
 *
 * 2. Added interactive menu for better user experience
 *
 * 3. No need for jboss-client.jar or complex configuration
 *
 * NOTE: In a real enterprise environment with WildFly/JBoss, you would use:
 * - JNDI lookup with InitialContext
 * - Remote EJB invocation
 * This simplified version demonstrates the EJB concepts without server setup
 */
public class SearchBookClient {

    // For demonstration, we instantiate directly
    // In production, this would be looked up via JNDI or injected
    private SearchBookFacadeRemote searchFacade;
    private SearchBookFacade beanInstance; // Keep reference for lifecycle callbacks

    public SearchBookClient() {
        // Direct instantiation for demonstration
        // In real scenario: ic.lookup("SearchBookFacade/remote")
        this.beanInstance = new SearchBookFacade();
        this.searchFacade = beanInstance;

        // Manually call lifecycle methods for demonstration
        beanInstance.initializeCountryBookList();
    }

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("   ATELIER EJB N°1 : STATELESS SESSION BEAN");
        System.out.println("=".repeat(60));
        System.out.println();

        SearchBookClient client = new SearchBookClient();
        client.runInteractiveDemo();
    }

    /**
     * Interactive demonstration of the Stateless Session Bean
     */
    public void runInteractiveDemo() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();

            System.out.print("\nYour choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> searchByType(scanner);
                case "2" -> searchByCountry(scanner);
                case "3" -> demonstrateStateless();
                case "4" -> {
                    System.out.println("\nExiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("\nInvalid choice! Please try again.");
            }
        }

        scanner.close();

        // Manually call @PreDestroy for demonstration
        // In a real EJB container, this would be automatic
        System.out.println();
        beanInstance.destroyBookList();
    }

    private void displayMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("MENU:");
        System.out.println("-".repeat(60));
        System.out.println("1. Search books by type");
        System.out.println("2. Search books by country");
        System.out.println("3. Demonstrate Stateless behavior");
        System.out.println("4. Exit");
        System.out.println("-".repeat(60));
    }

    /**
     * Search books by type
     */
    private void searchByType(Scanner scanner) {
        System.out.print("\nEnter book type (java/C++/Python): ");
        String bookType = scanner.nextLine().trim();

        System.out.println("\n[CLIENT] Searching for books of type: " + bookType);

        List<String> books = searchFacade.bookSearch(bookType);

        System.out.println("\n[CLIENT] Results:");
        if (books.isEmpty()) {
            System.out.println("  No books found for this type.");
        } else {
            for (int i = 0; i < books.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + books.get(i));
            }
        }
    }

    /**
     * Search books by country
     */
    private void searchByCountry(Scanner scanner) {
        System.out.print("\nEnter country name (Australia/Morocco): ");
        String country = scanner.nextLine().trim();

        System.out.println("\n[CLIENT] Searching for books about: " + country);

        List<String> books = searchFacade.searchBookByCountry(country);

        System.out.println("\n[CLIENT] Results:");
        if (books.isEmpty()) {
            System.out.println("  No books found for this country.");
        } else {
            for (int i = 0; i < books.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + books.get(i));
            }
        }
    }

    /**
     * Demonstrate Stateless behavior
     * Stateless beans don't maintain client-specific state between method calls
     */
    private void demonstrateStateless() {
        System.out.println("\n[DEMONSTRATION] Stateless Session Bean Behavior:");
        System.out.println("-".repeat(60));

        System.out.println("\nCalling bookSearch('java') multiple times...\n");

        for (int i = 1; i <= 3; i++) {
            System.out.println("Call #" + i + ":");
            List<String> books = searchFacade.bookSearch("java");
            System.out.println("  Returned " + books.size() + " books");
            System.out.println("  Bean instance: " + searchFacade.getClass().getSimpleName());
        }

        System.out.println("\nKEY CONCEPT:");
        System.out.println("  - Stateless beans don't maintain conversational state");
        System.out.println("  - Each method call is independent");
        System.out.println("  - Container can pool and reuse bean instances");
        System.out.println("  - Suitable for operations that don't require client-specific state");
    }
}
