package api.library.service;

import api.library.model.Author;
import api.library.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthorService {

    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    public Author saveAuthor(Author author) {
        return repository.save(author);
    }

    public Optional<Author> getAuthorById(UUID id) {
        return repository.findById(id);
    }

    public void deleteAuthor(Author author) {
        repository.delete(author);
    }
}
