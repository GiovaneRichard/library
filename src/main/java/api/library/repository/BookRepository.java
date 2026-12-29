package api.library.repository;

import api.library.model.Author;
import api.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {

    // Query Method
    // SELECT * FROM book WHERE id_author = id
    List<Book> findByAuthor(Author author);

    List<Book> findByTitle(String title);
    List<Book> findByIsbn(String isbn);
}
