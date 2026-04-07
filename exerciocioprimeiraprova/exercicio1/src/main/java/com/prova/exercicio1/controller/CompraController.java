package com.prova.exercicio1.controller;

import com.prova.exercicio1.model.CompraForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CompraController {

    /**
     * GET /compra — exibe o formulário vazio.
     */
    @GetMapping("/compra")
    public String exibirFormulario(Model model) {
        model.addAttribute("compraForm", new CompraForm());
        return "compra";
    }

    /**
     * POST /compra — recebe os dados, calcula e retorna os resultados
     *               na mesma página do formulário.
     */
    @PostMapping("/compra")
    public String calcularCompra(@ModelAttribute CompraForm compraForm, Model model) {

        // 1. Converte as entradas de String para números (conforme enunciado: Float.parseFloat)
        int codigo       = (int) Float.parseFloat(compraForm.getCodigo());
        float quantidade = Float.parseFloat(compraForm.getQuantidade());

        // 2. Determina o preço unitário — Tabela I
        float precoUnitario;
        if (codigo >= 1 && codigo <= 10) {
            precoUnitario = 10.00f;
        } else if (codigo >= 11 && codigo <= 20) {
            precoUnitario = 15.00f;
        } else if (codigo >= 21 && codigo <= 30) {
            precoUnitario = 20.00f;
        } else if (codigo >= 31 && codigo <= 40) {
            precoUnitario = 30.00f;
        } else {
            // Código inválido: retorna formulário com mensagem de erro
            model.addAttribute("erro", "Código inválido! Informe um código entre 1 e 40.");
            return "compra";
        }

        // 3. Calcula o preço total
        float precoTotal = precoUnitario * quantidade;

        // 4. Determina o percentual de desconto — Tabela II
        float percentualDesconto;
        if (precoTotal <= 250.00f) {
            percentualDesconto = 0.05f;   // 5%
        } else if (precoTotal <= 500.00f) {
            percentualDesconto = 0.10f;   // 10%
        } else {
            percentualDesconto = 0.15f;   // 15%
        }

        // 5. Calcula o valor do desconto e o preço final
        float desconto   = precoTotal * percentualDesconto;
        float precoFinal = precoTotal - desconto;

        // 6. Preenche o model com os resultados
        compraForm.setPrecoUnitario(precoUnitario);
        compraForm.setPrecoTotal(precoTotal);
        compraForm.setDesconto(desconto);
        compraForm.setPrecoFinal(precoFinal);
        compraForm.setCalculado(true);

        model.addAttribute("compraForm", compraForm);
        return "compra";
    }
}
