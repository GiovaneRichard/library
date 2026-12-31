package api.library.repository;

import api.library.enums.GenreEnum;
import api.library.model.Author;
import api.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


/**
 * @see BookRepositoryTest
 */
public interface BookRepository extends JpaRepository<Book, UUID> {

    // Query Method
    // SELECT * FROM book WHERE id_author = id
    List<Book> findByAuthor(Author author);

    List<Book> findByTitle(String title);
    List<Book> findByIsbn(String isbn);

    // SELECT * FROM book WHERE title=? and price=?
    List<Book> findByTitleAndPrice(String title, BigDecimal price);

    // SELECT * FROM book WHERE title=? or isbn=?
    List<Book> findByTitleOrIsbn(String title, String isbn);

    // SELECT * FROM book WHERE publication_date between ? and ?
    List<Book> findByPublicationDateBetween(LocalDate inicio, LocalDate fim);

    // JPQL -> feferencia as entidades e as propriedades
    @Query("select b from Book as b order by b.title, b.price")
    List<Book> getAllBooksOrderByTitleAndPrice();

    @Query("select a from Book as b join b.author a")
    List<Author> listAuthorsToBook();

    @Query("select distinct b.title from Book b")
    List<String> listNamesBooksDistincts();

    @Query("""
        select b.genre
        from Book b
        join b.author a
        where a.nationality = 'Brasileira'
        order by b.genre
    """)
    List<String> listGenrsAuthorBrazilian();

    // named parameters -> PARAMETROS NOMEADOS
    @Query("select b from Book b where b.genre = :genre order by :paramOrder")
    List<Book> findByGenre(@Param("genre") GenreEnum genreBook,
                           @Param("paramOrder") String nomePropriedade);

    // positional parameters
    @Query("select b from Book b where b.genre = ?1 order by ?2")
    List<Book> findByGenrePositionalParameters(GenreEnum genreBook, String nomePropriedade);

    @Modifying
    @Transactional
    @Query("delete from Book where genre = ?1")
    void deleteByGenre(GenreEnum genre);

    @Modifying
    @Transactional
    @Query("update Book set publicationDate = ?1")
    void updatePublicationDate(LocalDate newDate);

    boolean existsByAuthor(Author author);
}
