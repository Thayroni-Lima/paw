package com.prova.exercicio2.service;

import com.prova.exercicio2.model.Livro;
import com.prova.exercicio2.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    /** Salva um novo livro no banco */
    public Livro salvar(Livro livro) {
        return livroRepository.save(livro);
    }

    /** Retorna todos os livros cadastrados */
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }
}
