package com.guilherme.biblioteca.repository;

import com.guilherme.biblioteca.model.Aluguel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AluguelRepository extends JpaRepository<Aluguel, Long> {
}
