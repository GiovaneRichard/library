package api.library.controller;

import api.library.controller.dto.AuthorDto;
import api.library.controller.dto.ErroResposta;
import api.library.exceptions.OperacaoNaoPermitidaException;
import api.library.exceptions.RegistroDuplicadoException;
import api.library.model.Author;
import api.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("autores")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Object> salvar(@RequestBody @Valid AuthorDto author) {
        try {
            Author authorEntity = author.mapearParaAutor();
            service.saveAuthor(authorEntity);

            // http://localhost:8080/autores/id
            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(authorEntity.getId())
                    .toUri();

            return ResponseEntity.created(location).build();
        } catch (RegistroDuplicadoException e) {
            var erroDTO = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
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
    public ResponseEntity<Object> delete(@PathVariable("id") String id) {
        try {
            var idAuthor = UUID.fromString(id);
            Optional<Author> authorOptional = service.getAuthorById(idAuthor);

            if(authorOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            service.deleteAuthor(authorOptional.get());
            return ResponseEntity.noContent().build();
        } catch (OperacaoNaoPermitidaException e) {
            var erroResposta = ErroResposta.respostaPadrao(e.getMessage());
            return ResponseEntity.status(erroResposta.status()).body(erroResposta);
        }
    }

    @GetMapping
    public ResponseEntity<List<AuthorDto>> pesquisar(
            @RequestParam(value = "nome", required = false) String nome,
            @RequestParam(value = "nacionalidade", required = false) String nacionalidade) {

        List<Author> result = service.searchByExample(nome, nacionalidade);
        List<AuthorDto> listAuthor = result.stream().map(author -> new AuthorDto(
                author.getId(),
                author.getName(),
                author.getDateBirth(),
                author.getNationality())
        ).collect(Collectors.toList());

        return ResponseEntity.ok(listAuthor);
    }

    @PutMapping("{id}")
    public ResponseEntity<Object> atualizar(
            @PathVariable("id") String id,
            @RequestBody @Valid AuthorDto dto) {

        try {
            var idAuthor = UUID.fromString(id);
            Optional<Author> authorOptional = service.getAuthorById(idAuthor);

            if (authorOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            var author = authorOptional.get();
            author.setName(dto.name());
            author.setDateBirth(dto.dateBirth());
            author.setNationality(dto.nationality());

            service.updateAuthor(author);

            return ResponseEntity.noContent().build();
        } catch (RegistroDuplicadoException e) {
            var erroDTO = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
    }
}
