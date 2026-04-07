package com.prova.exercicio2.controller;

import com.prova.exercicio2.model.Livro;
import com.prova.exercicio2.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    // -------------------------------------------------------
    // CADASTRO
    // -------------------------------------------------------

    /** GET /livros/cadastrar — exibe o formulário de cadastro */
    @GetMapping("/cadastrar")
    public String exibirFormularioCadastro(Model model) {
        model.addAttribute("livro", new Livro());
        model.addAttribute("statusOpcoes", Livro.StatusLivro.values());
        return "cadastrar";
    }

    /** POST /livros/cadastrar — salva o livro e redireciona para a listagem */
    @PostMapping("/cadastrar")
    public String cadastrarLivro(@ModelAttribute Livro livro) {
        livroService.salvar(livro);
        return "redirect:/livros/listar";
    }

    // -------------------------------------------------------
    // LISTAGEM
    // -------------------------------------------------------

    /** GET /livros/listar — exibe todos os livros cadastrados */
    @GetMapping("/listar")
    public String listarLivros(Model model) {
        model.addAttribute("livros", livroService.listarTodos());
        return "listar";
    }

    // -------------------------------------------------------
    // ROTA RAIZ — redireciona para listagem
    // -------------------------------------------------------
    @GetMapping
    public String index() {
        return "redirect:/livros/listar";
    }
}
