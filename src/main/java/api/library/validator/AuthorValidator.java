package api.library.validator;

import api.library.model.Author;
import api.library.repository.AuthorRepository;
import org.springframework.stereotype.Component;

@Component
public class AuthorValidator {

    private AuthorRepository repository;

    public AuthorValidator(AuthorRepository repository) {
        this.repository = repository;
    }

    public void validar(Author author) {

    }
}
