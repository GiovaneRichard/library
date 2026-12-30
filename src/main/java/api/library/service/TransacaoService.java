package api.library.service;

import api.library.enums.GenreEnum;
import api.library.model.Author;
import api.library.model.Book;
import api.library.repository.AuthorRepository;
import api.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransacaoService {

    @Autowired
    AuthorRepository authorRepository;
    @Autowired
    BookRepository bookRepository;

    @Transactional
    public void saveBookWithPhoto() {
        // salva o livro
        // repository.save(book);

        // pega o id do livro = book.getId();
        // var id = book.getId();

        // salvar foto do livro -> bucket na nuvem
        // bucketService.salvar(book.getFoto(), id + ",png");

        // atualizar o nome arquivo que foi salvo
        // book.setNomeArquivoFoto(id + ".png");
    }

    @Transactional
    public void atualizacaoSemAtualizar() {
        var book = bookRepository
                .findById(UUID.fromString("1221a078-3450-46c3-93cb-0476bd113501"))
                .orElse(null);

        book.setPublicationDate(LocalDate.of(2024, 6, 1));
    }

    @Transactional
    public void executar() {
        Author author = new Author();
        author.setName("Aluízio de Azevedo");
        author.setNationality("Brasileira");
        author.setDateBirth(LocalDate.of(1880, 5, 12));

        authorRepository.save(author);

        Book book = new Book();
        book.setIsbn("123654789");
        book.setTitle("Livro do Aluízio");
        book.setGenre(GenreEnum.AVENTURA);
        book.setPrice(BigDecimal.valueOf(150.12));
        book.setPublicationDate(LocalDate.of(2000, 4, 12));
        book.setAuthor(author);

        bookRepository.save(book);

        if(author.getName().equals("Joaquim Nabuco")) {
            throw new RuntimeException("Rollback!");
        }
    }
}
