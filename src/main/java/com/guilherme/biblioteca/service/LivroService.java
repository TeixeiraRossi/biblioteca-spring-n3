package com.guilherme.biblioteca.service;

import com.guilherme.biblioteca.model.Livro;
import com.guilherme.biblioteca.repository.LivroRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public List<Livro> listar() {
        return repository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Livro não encontrado"
                ));
    }

    @Transactional
    public Livro cadastrar(Livro dados) {
        Livro livro = new Livro();
        preencherCampos(livro, dados);
        return repository.save(livro);
    }

    @Transactional
    public Livro atualizar(Long id, Livro dados) {
        Livro livro = buscarPorId(id);
        preencherCampos(livro, dados);
        return repository.save(livro);
    }

    @Transactional
    public void excluir(Long id) {
        Livro livro = buscarPorId(id);
        try {
            repository.delete(livro);
            repository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Devolva o livro antes de excluí-lo", e);
        }
    }

    private void preencherCampos(Livro livro, Livro dados) {
        livro.setTitulo(dados.getTitulo());
        livro.setAutor(dados.getAutor());
        livro.setCodigoIsbn(dados.getCodigoIsbn());
        livro.setPreco(dados.getPreco());
        livro.setAnoPublicacao(dados.getAnoPublicacao());
    }
}
