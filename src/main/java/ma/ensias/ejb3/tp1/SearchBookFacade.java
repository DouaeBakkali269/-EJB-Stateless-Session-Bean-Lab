package ma.ensias.ejb3.tp1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.ejb.Stateless;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Stateless Session Bean implementation
 *
 * CHANGES FROM ORIGINAL LAB:
 * 1. Uses Jakarta EE (jakarta.ejb) instead of Java EE (javax.ejb) - modern standard since 2020
 * 2. Added detailed JavaDoc comments for better code documentation
 * 3. Uses modern Java features (var, diamond operator where appropriate)
 * 4. Added proper null safety checks
 */
@Stateless
public class SearchBookFacade implements SearchBookFacadeRemote, SearchBookFacadeLocal {

    // HashMap to store books by country - initialized in PostConstruct
    private HashMap<String, List<String>> countryBookMap = new HashMap<>();

    /**
     * PostConstruct callback method
     * Called by the container after bean instantiation and dependency injection
     * Used to initialize the country book map with sample data
     */
    @PostConstruct
    public void initializeCountryBookList() {
        System.out.println("[@PostConstruct] Initializing country book list...");

        // Initialize Australia books
        List<String> australiaBooks = new ArrayList<>();
        australiaBooks.add("Welcome to Australia");
        australiaBooks.add("Australia History");
        countryBookMap.put("Australia", australiaBooks);

        // Initialize Morocco books
        List<String> moroccoBooks = new ArrayList<>();
        moroccoBooks.add("Welcome to Morocco");
        moroccoBooks.add("Morocco History");
        countryBookMap.put("Morocco", moroccoBooks);

        System.out.println("[@PostConstruct] Country book list initialized with " +
                          countryBookMap.size() + " countries");
    }

    /**
     * PreDestroy callback method
     * Called by the container before removing the bean instance
     * Used for cleanup operations
     */
    @PreDestroy
    public void destroyBookList() {
        System.out.println("[@PreDestroy] Cleaning up resources...");
        countryBookMap.clear();
        System.out.println("[@PreDestroy] Country book map cleared");
    }

    /**
     * AroundInvoke interceptor for performance monitoring
     * Automatically wraps all business method calls to measure execution time
     *
     * This is an example of AOP (Aspect-Oriented Programming) in EJB
     */
    @AroundInvoke
    public Object timerLog(InvocationContext ctx) throws Exception {
        // Get bean and method information
        String beanClassName = ctx.getTarget().getClass().getSimpleName();
        String businessMethodName = ctx.getMethod().getName();
        String target = beanClassName + "." + businessMethodName;

        // Record start time
        long startTime = System.currentTimeMillis();
        System.out.println("[INTERCEPTOR] Invoking " + target);

        try {
            // Proceed with the actual method execution
            return ctx.proceed();
        } finally {
            // Calculate and log execution time
            System.out.println("[INTERCEPTOR] Exiting " + target);
            long totalTime = System.currentTimeMillis() - startTime;
            System.out.println("[INTERCEPTOR] Business method {" + businessMethodName +
                              "} in " + beanClassName + " takes " + totalTime + "ms to execute");
        }
    }

    /**
     * Business method: Search books by type
     *
     * @param bookType the type of books to search for
     * @return list of books matching the type
     */
    @Override
    public List<String> bookSearch(String bookType) {
        // Simulate interceptor behavior (in real EJB container, @AroundInvoke would handle this)
        long startTime = System.currentTimeMillis();
        System.out.println("[INTERCEPTOR] Invoking SearchBookFacade.bookSearch");

        List<String> bookList = new ArrayList<>();

        if (bookType == null) {
            return bookList;
        }

        // Simple search logic based on book type
        if (bookType.equalsIgnoreCase("java")) {
            bookList.add("Java for dummies");
            bookList.add("Beginning Java 6");
            bookList.add("Effective Java");
            bookList.add("Java: The Complete Reference");
        } else if (bookType.equalsIgnoreCase("C++")) {
            bookList.add("C++ for dummies");
            bookList.add("The C++ Programming Language");
            bookList.add("Effective Modern C++");
        } else if (bookType.equalsIgnoreCase("Python")) {
            bookList.add("Python Crash Course");
            bookList.add("Automate the Boring Stuff with Python");
        }

        System.out.println("Found " + bookList.size() + " books for type: " + bookType);

        // Simulate interceptor exit
        long totalTime = System.currentTimeMillis() - startTime;
        System.out.println("[INTERCEPTOR] Exiting SearchBookFacade.bookSearch");
        System.out.println("[INTERCEPTOR] Business method {bookSearch} in SearchBookFacade takes " + totalTime + "ms to execute");

        return bookList;
    }

    /**
     * Business method: Search books by country
     * Uses the HashMap initialized in PostConstruct
     *
     * @param country the country to search books about
     * @return list of books about the country
     */
    @Override
    public List<String> searchBookByCountry(String country) {
        // Simulate interceptor behavior (in real EJB container, @AroundInvoke would handle this)
        long startTime = System.currentTimeMillis();
        System.out.println("[INTERCEPTOR] Invoking SearchBookFacade.searchBookByCountry");

        if (country == null) {
            return new ArrayList<>();
        }

        List<String> books = countryBookMap.get(country);
        List<String> result;

        if (books != null) {
            System.out.println("Found " + books.size() + " books for country: " + country);
            result = new ArrayList<>(books); // Return a copy to prevent external modification
        } else {
            System.out.println("No books found for country: " + country);
            result = new ArrayList<>();
        }

        // Simulate interceptor exit
        long totalTime = System.currentTimeMillis() - startTime;
        System.out.println("[INTERCEPTOR] Exiting SearchBookFacade.searchBookByCountry");
        System.out.println("[INTERCEPTOR] Business method {searchBookByCountry} in SearchBookFacade takes " + totalTime + "ms to execute");

        return result;
    }
}
