package api.library.controller.dto;

import api.library.model.Author;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record AuthorDto(
        UUID id,
        @NotBlank(message = "Campo obrigatório")
        String name,
        @NotNull(message = "Campo obrigatório")
        LocalDate dateBirth,
        @NotBlank(message = "Campo obrigatório")
        String nationality) {

    public Author mapearParaAutor() {
        Author author = new Author();
        author.setName(this.name);
        author.setDateBirth(this.dateBirth);
        author.setNationality(this.nationality);
        return author;
    }
}
