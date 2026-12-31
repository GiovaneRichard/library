package api.library.validator;

import api.library.exceptions.RegistroDuplicadoException;
import api.library.model.Author;
import api.library.repository.AuthorRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuthorValidator {

    private AuthorRepository repository;

    public AuthorValidator(AuthorRepository repository) {
        this.repository = repository;
    }

    public void validar(Author author) {
        if(existeAuthorCadastrado(author)) {
            throw new RegistroDuplicadoException("Autor já cadastrado");
        }
    }

    private boolean existeAuthorCadastrado(Author author) {
        Optional<Author> authorEncontrado = repository.findByNameAndDateBirthAndNationality(
                author.getName(), author.getDateBirth(), author.getNationality()
        );

        // cadastrando
        if(author.getId() == null) {
            return authorEncontrado.isPresent();
        }

        // atualizando
        return authorEncontrado.isPresent() && !author.getId().equals(authorEncontrado.get().getId());
    }
}
