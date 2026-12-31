package api.library.service;

import api.library.model.Author;
import api.library.repository.AuthorRepository;
import api.library.validator.AuthorValidator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthorService {

    private final AuthorRepository repository;
    private final AuthorValidator validator;

    public AuthorService(AuthorRepository repository, AuthorValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public Author saveAuthor(Author author) {
        validator.validar(author);
        return repository.save(author);
    }

    public void updateAuthor(Author author) {
        if(author.getId() == null) {
            throw new IllegalArgumentException("Para atuaizar é necessário que o autor esteja cadastrado!");
        }

        validator.validar(author);
        repository.save(author);
    }

    public Optional<Author> getAuthorById(UUID id) {
        return repository.findById(id);
    }

    public void deleteAuthor(Author author) {
        repository.delete(author);
    }

    public List<Author> searchAuthor(String name, String nacionality) {
        if(name != null && nacionality != null) {
            return repository.findByNameAndNationality(name, nacionality);
        }

        if(name != null) {
            return repository.findByName(name);
        }

        if(nacionality != null) {
            return repository.findByNationality(nacionality);
        }

        return repository.findAll();
    }
}
