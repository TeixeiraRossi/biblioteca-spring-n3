package com.guilherme.biblioteca;

import com.guilherme.biblioteca.model.Aluguel;
import com.guilherme.biblioteca.model.Cliente;
import com.guilherme.biblioteca.model.Livro;
import com.guilherme.biblioteca.service.AluguelService;
import com.guilherme.biblioteca.service.LivroService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AluguelServiceTests {
    @Autowired
    private AluguelService alugueis;

    @Autowired
    private LivroService livros;

    @Test
    void livroSoFicaDisponivelParaOutroClienteDepoisDaDevolucao() {
        Cliente ana = alugueis.cadastrarCliente("Ana");
        Cliente bia = alugueis.cadastrarCliente("Bia");
        Livro livro = new Livro();
        livro.setTitulo("Livro de teste");
        livro.setAutor("Autor");
        livro.setCodigoIsbn("001");
        livro.setAnoPublicacao(LocalDate.of(2025, 1, 1));
        Long livroId = livros.cadastrar(livro).getId();

        Aluguel primeiro = alugueis.alugar(ana.getId(), livroId);
        assertEquals(HttpStatus.CONFLICT, assertThrows(ResponseStatusException.class,
                () -> alugueis.alugar(bia.getId(), livroId)).getStatusCode());
        assertEquals(HttpStatus.CONFLICT, assertThrows(ResponseStatusException.class,
                () -> livros.excluir(livroId)).getStatusCode());

        alugueis.devolver(primeiro.getId());
        Aluguel segundo = alugueis.alugar(bia.getId(), livroId);
        assertEquals(bia.getId(), segundo.getCliente().getId());
        assertNotEquals(primeiro.getId(), segundo.getId());
        alugueis.devolver(segundo.getId());
        livros.excluir(livroId);
    }
}
