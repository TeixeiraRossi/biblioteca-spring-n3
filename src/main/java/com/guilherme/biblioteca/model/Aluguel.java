package com.guilherme.biblioteca.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "alugueis")
public class Aluguel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @OneToOne(optional = false)
    @JoinColumn(name = "livro_id", nullable = false, unique = true)
    private Livro livro;

    @Column(name = "data_retirada", nullable = false)
    private LocalDate dataRetirada;

    protected Aluguel() {
    }

    public Aluguel(Cliente cliente, Livro livro) {
        this.cliente = cliente;
        this.livro = livro;
        this.dataRetirada = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }
}
