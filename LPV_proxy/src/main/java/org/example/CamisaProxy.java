package org.example;

public class CamisaProxy implements Roupa {
    private String nome;
    private Camisa camisaReal;

    public CamisaProxy(String nome) {
        this.nome = nome;
    }

    @Override
    public String getNome() {

        return nome;
    }

    @Override
    public String obterMoldeCostura() {
        if (camisaReal == null) {
            camisaReal = new Camisa(nome);
        }
        return camisaReal.obterMoldeCostura();
    }
}