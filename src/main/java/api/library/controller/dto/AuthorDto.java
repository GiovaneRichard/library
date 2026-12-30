package api.library.controller.dto;

import api.library.model.Author;

import java.time.LocalDate;
import java.util.UUID;

public record AuthorDto(
        UUID id,
        String name,
        LocalDate dateBirth,
        String nationality) {

    public Author mapearParaAutor() {
        Author author = new Author();
        author.setName(this.name);
        author.setDateBirth(this.dateBirth);
        author.setNationality(this.nationality);
        return author;
    }
}
