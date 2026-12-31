package api.library.service;

import api.library.exceptions.OperacaoNaoPermitidaException;
import api.library.model.Author;
import api.library.repository.AuthorRepository;
import api.library.repository.BookRepository;
import api.library.validator.AuthorValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
// @RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository repository;
    private final AuthorValidator validator;
    private final BookRepository bookRepository;

    public AuthorService(AuthorRepository repository, AuthorValidator validator, BookRepository bookRepository) {
        this.repository = repository;
        this.validator = validator;
        this.bookRepository = bookRepository;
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
        if(hasBook(author)) {
            throw new OperacaoNaoPermitidaException("Não é permitido excluir um autor com livros cadastrados!");
        }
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

    public boolean hasBook(Author author) {
        return bookRepository.existsByAuthor(author);
    }

    public List<Author> searchByExample(String nome, String nacionalidade) {
        var author = new Author();
        author.setName(nome);
        author.setNationality(nacionalidade);

        ExampleMatcher matcher = ExampleMatcher
                .matching()
                .withIgnoreNullValues()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        Example<Author> authorExample = Example.of(author, matcher);
        return repository.findAll(authorExample);
    }
}
