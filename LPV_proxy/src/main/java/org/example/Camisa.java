package org.example;

public class Camisa implements Roupa {
    private String nome;
    private String moldeCostura; // Dado pesado

    public Camisa(String nome) {
        this.nome = nome;
        this.moldeCostura = "Instruções do molde para " + nome + ": Costurar gola, pregar 5 botões e fazer bainha.";
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String obterMoldeCostura() {
        return moldeCostura;
    }
}