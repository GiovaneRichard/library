package api.library.repository;

import api.library.model.Author;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AuthorRepositoryTest {

    @Autowired
    AuthorRepository repository;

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
}
