package api.library.model;

import api.library.enums.GenreEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "book")
@Data
@ToString(exclude = "author")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 20)
    private String isbn;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(name = "publication_date")
    private LocalDate publicationDate;

    @Enumerated(EnumType.STRING)
    private GenreEnum genre;

    @Column(precision = 18, scale = 2)
    private BigDecimal price;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(name = "id_author")
    private Author author;
}
