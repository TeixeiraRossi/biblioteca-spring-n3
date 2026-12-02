package com.guilherme.biblioteca.controller;

import com.guilherme.biblioteca.model.Aluguel;
import com.guilherme.biblioteca.model.Cliente;
import com.guilherme.biblioteca.service.AluguelService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AluguelController {
    private final AluguelService service;

    public AluguelController(AluguelService service) {
        this.service = service;
    }

    public record CadastroCliente(String nome) {}
    public record PedidoAluguel(Long clienteId, Long livroId) {}

    @PostMapping("/clientes")
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente cadastrarCliente(@RequestBody CadastroCliente dados) {
        return service.cadastrarCliente(dados.nome());
    }

    @PostMapping("/alugueis")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluguel alugar(@RequestBody PedidoAluguel pedido) {
        return service.alugar(pedido.clienteId(), pedido.livroId());
    }

    @GetMapping("/alugueis")
    public List<Aluguel> listar() {
        return service.listar();
    }

    @DeleteMapping("/alugueis/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void devolver(@PathVariable("id") Long id) {
        service.devolver(id);
    }
}
