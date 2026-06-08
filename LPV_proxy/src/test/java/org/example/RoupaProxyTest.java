package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoupaProxyTest {

    @Test
    public void deveRetornarNomeSemInstanciarObjetoPesado() {
        Roupa camisa = new CamisaProxy("Camisa Social Branca");

        assertEquals("Camisa Social Branca", camisa.getNome());
    }

    @Test
    public void deveCarregarMoldeApenasQuandoSolicitado() {
        Roupa camisa = new CamisaProxy("Camisa Social Branca");

        assertEquals("Instruções do molde para Camisa Social Branca: Costurar gola, pregar 5 botões e fazer bainha.", camisa.obterMoldeCostura());
    }
}