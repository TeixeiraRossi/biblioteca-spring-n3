package com.guilherme.biblioteca.service;

import com.guilherme.biblioteca.model.Aluguel;
import com.guilherme.biblioteca.model.Cliente;
import com.guilherme.biblioteca.model.Livro;
import com.guilherme.biblioteca.repository.AluguelRepository;
import com.guilherme.biblioteca.repository.ClienteRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AluguelService {
    private final ClienteRepository clientes;
    private final LivroService livros;
    private final AluguelRepository alugueis;

    public AluguelService(ClienteRepository clientes, LivroService livros, AluguelRepository alugueis) {
        this.clientes = clientes;
        this.livros = livros;
        this.alugueis = alugueis;
    }

    public Cliente cadastrarCliente(String nome) {
        if (nome == null || nome.isBlank() || nome.strip().length() > 255) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe um nome com até 255 caracteres");
        }
        return clientes.save(new Cliente(nome.strip()));
    }

    @Transactional
    public Aluguel alugar(Long clienteId, Long livroId) {
        if (clienteId == null || livroId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe clienteId e livroId");
        }
        Cliente cliente = clientes.findById(clienteId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
        Livro livro = livros.buscarPorId(livroId);
        try {
            return alugueis.saveAndFlush(new Aluguel(cliente, livro));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Livro indisponível para aluguel", e);
        }
    }

    public List<Aluguel> listar() {
        return alugueis.findAll();
    }

    @Transactional
    public void devolver(Long id) {
        Aluguel aluguel = alugueis.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluguel não encontrado"));
        alugueis.delete(aluguel);
    }
}
