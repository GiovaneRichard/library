package api.library.controller;

import api.library.controller.dto.AuthorDto;
import api.library.model.Author;
import api.library.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("autores")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> salvar(@RequestBody AuthorDto author) {
        Author authorEntity = author.mapearParaAutor();
        service.saveAuthor(authorEntity);

        // http://localhost:8080/autores/id
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(authorEntity.getId())
                .toUri();

        return  ResponseEntity.created(location).build();
    }

    @GetMapping("{id}")
    public ResponseEntity<AuthorDto> obterDetalhes(@PathVariable("id") String id) {
        var idAuthor = UUID.fromString(id);
        Optional<Author> authorOptional = service.getAuthorById(idAuthor);

        if(authorOptional.isPresent()) {
            Author author = authorOptional.get();
            AuthorDto dto = new AuthorDto(
                    author.getId(),
                    author.getName(),
                    author.getDateBirth(),
                    author.getNationality()
            );

            return ResponseEntity.ok(dto);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) {
        var idAuthor = UUID.fromString(id);
        Optional<Author> authorOptional = service.getAuthorById(idAuthor);

        if(authorOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.deleteAuthor(authorOptional.get());
        return ResponseEntity.noContent().build();
    }
}
