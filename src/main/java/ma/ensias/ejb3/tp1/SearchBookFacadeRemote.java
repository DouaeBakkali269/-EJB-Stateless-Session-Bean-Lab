package ma.ensias.ejb3.tp1;

import jakarta.ejb.Remote;
import java.util.List;

/**
 * Remote business interface for SearchBookFacade
 * Allows clients to call the bean from different JVMs
 */
@Remote
public interface SearchBookFacadeRemote {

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
