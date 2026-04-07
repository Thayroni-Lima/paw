package com.prova.exercicio2.repository;

import com.prova.exercicio2.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    // JpaRepository já fornece: save(), findAll(), findById(), deleteById(), etc.
}
