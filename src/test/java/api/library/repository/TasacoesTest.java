package api.library.repository;

import api.library.enums.GenreEnum;
import api.library.model.Author;
import api.library.model.Book;
import api.library.service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootTest
public class TasacoesTest {

    @Autowired
    TransacaoService transacaoService;

    /**
     * Commit -> confirma as alterações
     * Rollback -> desfaz as alterações
     */
    @Test
    void transacaoSimplesTest() {
        transacaoService.executar();
    }

    @Test
    void transacaoManagedTest() {
        transacaoService.atualizacaoSemAtualizar();
    }
}
