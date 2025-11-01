package ma.ensias.ejb3.tp1;

import jakarta.ejb.Local;
import java.util.List;

/**
 * Local business interface for SearchBookFacade
 * For clients running in the same JVM as the EJB
 */
@Local
public interface SearchBookFacadeLocal {

    /**
     * Search for books by type/category
     * @param bookType the type of book to search for (e.g., "java", "C++")
     * @return list of book titles matching the type
     */
    List<String> bookSearch(String bookType);

    /**
     * Search for books by country
     * @param country the country to search books about
     * @return list of book titles about the country
     */
    List<String> searchBookByCountry(String country);
}
