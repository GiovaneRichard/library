package api.library.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "author")
@Data
@ToString(exclude = "books")
@EntityListeners(AuditingEntityListener.class)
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

   @CreatedDate
   @Column(name = "created_at")
   private LocalDateTime createdAt;

   @LastModifiedDate
   @Column(name = "updated_at")
   private LocalDateTime updatedAt;

   @Column(name = "id_user")
   private UUID idUser;
}
