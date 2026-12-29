package api.library.repository;

import api.library.enums.GenreEnum;
import api.library.model.Author;
import api.library.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AuthorRepositoryTest {

    @Autowired
    AuthorRepository repository;
    @Autowired
    BookRepository bookRepository;

    @Test
    public void salvarAuthorTest() {
        Author author = new Author();
        author.setName("Autor teste");
        author.setNationality("Brasileira");
        author.setDateBirth(LocalDate.of(1980, 4, 12));

        var authorSave = repository.save(author);
        System.out.println("Autor salva" + authorSave);
    }

    @Test
    public void editAuthorTest() {
        var id = UUID.fromString("b0cc044d-fe84-4795-acaf-cf8352c7911d");

        Optional<Author> existsAuthor = repository.findById(id);

        if(existsAuthor.isPresent()) {
            Author authorEncontrado = existsAuthor.get();
            System.out.println("Dados do author:");
            System.out.println(authorEncontrado);

        authorEncontrado.setDateBirth(LocalDate.of(1960, 6, 20));

        repository.save(authorEncontrado);
        }
    }

    @Test
    public void listAuthorTest() {
        List<Author> lista = repository.findAll();
        lista.forEach(System.out::println);
    }

    @Test
    public void countAuthorTest() {
        System.out.println("Contagem de autores -> " + repository.count());
    }

    @Test
    public void deleteAuthorById() {
        var id = UUID.fromString("7d08bc3f-7f89-4925-a52a-4c40e294738e");

       Optional<Author> existingAuthor = repository.findById(id);

       if(existingAuthor.isPresent()) {
           repository.deleteById(id);
       }
    }

    @Test
    public void deleteAuthorByObject() {
        var id = UUID.fromString("a1cc5ea2-1098-4553-b421-313b0cd339e2");

        Optional<Author> existingAuthor = repository.findById(id);

        if(existingAuthor.isPresent()) {
            var author = existingAuthor.get();
            repository.delete(author);
        }
    }

    @Test
    void saveAuthorWithBooksTest() {
        Author author = new Author();
        author.setName("Aluísio de Azevedo");
        author.setNationality("Brasileira");
        author.setDateBirth(LocalDate.of(1890, 4, 2));

        Book books = new Book();
        books.setIsbn("1234567822455");
        books.setTitle("O Homem");
        books.setGenre(GenreEnum.ROMANCE);
        books.setPrice(BigDecimal.valueOf(156,99));
        books.setPublicationDate(LocalDate.of(1980, 1, 12));
        books.setAuthor(author);

        Book books2 = new Book();
        books2.setIsbn("12345678741455");
        books2.setTitle("O Homem 2");
        books2.setGenre(GenreEnum.ROMANCE);
        books2.setPrice(BigDecimal.valueOf(180));
        books2.setPublicationDate(LocalDate.of(1980, 1, 12));
        books2.setAuthor(author);

        author.setBooks(new ArrayList<>());
        author.getBooks().add(books);
        author.getBooks().add(books2);

        repository.save(author);

        bookRepository.saveAll(author.getBooks());
    }

    @Test
    void listBookAuthorTest() {
        var id = UUID.fromString("92b858f2-01a1-443d-b5a4-08ea6f401440");
        var author = repository.findById(id).get();

        List<Book> listBooks = bookRepository.findByAuthor(author);
        author.setBooks(listBooks);

        author.getBooks().forEach(System.out::println);
    }

    @Test
    void findByTitleTest() {
        List<Book> listBooks = bookRepository.findByTitle("O Homem");
        listBooks.forEach(System.out::println);
    }

    @Test
    void findByIsbnTest() {
        List<Book> listBooks = bookRepository.findByIsbn("12345678987");
        listBooks.forEach(System.out::println);
    }

    @Test
    void findByTitleAndPriceTest() {
        var price = BigDecimal.valueOf(160);
        var titlePesquisa = "Grande Sertão Veredas";

        List<Book> listBooks = bookRepository.findByTitleAndPrice(titlePesquisa, price);
        listBooks.forEach(System.out::println);
    }
}
