package com.prova.exercicio1.model;

/**
 * Representa os dados enviados pelo formulário e o resultado dos cálculos.
 */
public class CompraForm {

    // --- Entradas do usuário ---
    private String codigo;      // código do produto (ex: "5")
    private String quantidade;  // quantidade comprada (ex: "10")

    // --- Resultados calculados pelo controller ---
    private Float precoUnitario;
    private Float precoTotal;
    private Float desconto;
    private Float precoFinal;

    // Indica se os resultados já foram calculados (controla exibição da tabela)
    private boolean calculado = false;

    // ---- Getters e Setters ----

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getQuantidade() { return quantidade; }
    public void setQuantidade(String quantidade) { this.quantidade = quantidade; }

    public Float getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(Float precoUnitario) { this.precoUnitario = precoUnitario; }

    public Float getPrecoTotal() { return precoTotal; }
    public void setPrecoTotal(Float precoTotal) { this.precoTotal = precoTotal; }

    public Float getDesconto() { return desconto; }
    public void setDesconto(Float desconto) { this.desconto = desconto; }

    public Float getPrecoFinal() { return precoFinal; }
    public void setPrecoFinal(Float precoFinal) { this.precoFinal = precoFinal; }

    public boolean isCalculado() { return calculado; }
    public void setCalculado(boolean calculado) { this.calculado = calculado; }
}
