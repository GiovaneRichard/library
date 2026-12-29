package api.library.repository;

import api.library.model.Author;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AuthorRepositoryTest {

    @Autowired
    AuthorRepository repository;

    @Test
    public void salvarTest() {
        Author author = new Author();
        author.setName("Machado de Assis");
        author.setNationality("Brasileira");
        author.setDateBirth(LocalDate.of(1950, 6, 22));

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
}
