package api.library.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "author")
@Data
@ToString(exclude = "books")
public class Author {
   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

   @Column(name = "name", length = 100, nullable = false)
    private String name;

   @Column(name = "date_birth")
   private LocalDate dateBirth;

   @Column(nullable = false, length = 50)
   private String nationality;

   @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
   private List<Book> books;
}
