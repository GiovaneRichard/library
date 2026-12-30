package api.library.repository;

import api.library.enums.GenreEnum;
import api.library.model.Author;
import api.library.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookRepositoryTest {

    @Autowired
    BookRepository repository;
    @Autowired
    AuthorRepository authorRepository;

    @Test
    void saveBookTest() {
        Book book = new Book();
        book.setIsbn("12345671287");
        book.setTitle("Livro teste deleção");
        book.setGenre(GenreEnum.AVENTURA);
        book.setPrice(BigDecimal.valueOf(130.20));
        book.setPublicationDate(LocalDate.of(1970, 1, 1));

        Author author = authorRepository
                .findById(UUID.fromString("8538bb7b-af8b-488e-9d6d-016f43153ea0"))
                .orElse(null);

        book.setAuthor(author);

        repository.save(book);
    }

    @Test
    void saveBookAndAuthorTest() {
        Book book = new Book();
        book.setIsbn("1234567894455");
        book.setTitle("Livro teste");
        book.setGenre(GenreEnum.ROMANCE);
        book.setPrice(BigDecimal.valueOf(156,99));
        book.setPublicationDate(LocalDate.of(1980, 1, 12));

        Author author = new Author();
        author.setName("Autor teste");
        author.setNationality("Brasileira");
        author.setDateBirth(LocalDate.of(1985, 4, 2));

        authorRepository.save(author);

        book.setAuthor(author);

        repository.save(book);
    }

    @Test
    void editAuthorToBook() {
        UUID id = UUID.fromString("662fbdb3-da92-4756-8673-0af4d3626dd3");
        var bookUpdate = repository.findById(id).orElse(null);

        UUID idAuthor = UUID.fromString("b0cc044d-fe84-4795-acaf-cf8352c7911d");
        Author author = authorRepository.findById(idAuthor).orElse(null);

        bookUpdate.setAuthor(author);

        repository.save(bookUpdate);
    }

    @Test
    @Transactional
    void findBookTest() {
        UUID id = UUID.fromString("6b0e23ae-de9e-4719-9c78-84c430553c09");
        Book book = repository.findById(id).orElse(null);
        System.out.println("Livro: ->");
        System.out.println(book.getTitle());

        System.out.println("Author: ->");
        System.out.println(book.getAuthor().getName());
    }

    @Test
    void listBooksWithQueryJPQL() {
        var request = repository.getAllBooksOrderByTitleAndPrice();
        request.forEach(System.out::println);
    }

    @Test
    void listAuthorsToBooksTest() {
        var request = repository.listAuthorsToBook();
        request.forEach(System.out::println);
    }

    @Test
    void listNamesBooksDistinctsTest() {
        var request = repository.listNamesBooksDistincts();
        request.forEach(System.out::println);
    }

    @Test
    void listGenresAuthorsBrazilianTest() {
        var request = repository.listGenrsAuthorBrazilian();
        request.forEach(System.out::println);
    }

    @Test
    void listBookForGenreTest() {
        var request = repository.findByGenre(GenreEnum.ROMANCE, "title");
        request.forEach(System.out::println);
    }

    @Test
    void listBookForGenrePositionalParametersTest() {
        var request = repository.findByGenre(GenreEnum.ROMANCE, "title");
        request.forEach(System.out::println);
    }

    @Test
    void deleteBookForGenreTest() {
        repository.deleteByGenre(GenreEnum.AVENTURA);
    }

    @Test
    void updatePublicationDateTest() {
        repository.updatePublicationDate(LocalDate.of(2000, 1, 5));
    }
}