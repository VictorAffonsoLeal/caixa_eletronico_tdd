package com.caixa;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

/**
 * Testes unitários para a classe CaixaEletronico
 * Desenvolvidos seguindo TDD (Test-Driven Development)
 */
@RunWith(MockitoJUnitRunner.class)
public class CaixaEletronicoTest {

    private CaixaEletronico caixa;

    @Mock
    private RegistroTransacoes registroTransacoes;

    @Before
    public void setUp() {
        caixa = new CaixaEletronico(registroTransacoes);
    }

    // ========== TESTES DE VALIDAÇÃO ==========

    @Test(expected = IllegalArgumentException.class)
    public void testSaqueComValorInvalido_NaoMultiploDeDez() {
        caixa.sacar(35);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSaqueComValorInvalido_5() {
        caixa.sacar(5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSaqueComValorInvalido_15() {
        caixa.sacar(15);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSaqueComValorZero() {
        caixa.sacar(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSaqueComValorNegativo() {
        caixa.sacar(-50);
    }

    // ========== TESTES COM VALORES VÁLIDOS ==========

    @Test
    public void testSaqueDeValorMinimo_10() {
        ResultadoSaque resultado = caixa.sacar(10);
        
        assertEquals(0, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());
        assertEquals(1, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDeValorSimples_20() {
        ResultadoSaque resultado = caixa.sacar(20);
        
        assertEquals(0, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(1, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        assertEquals(1, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDeValorSimples_50() {
        ResultadoSaque resultado = caixa.sacar(50);
        
        assertEquals(0, resultado.getNotas100());
        assertEquals(1, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        assertEquals(1, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDeValorSimples_100() {
        ResultadoSaque resultado = caixa.sacar(100);
        
        assertEquals(1, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        assertEquals(1, resultado.getTotalNotas());
    }

    // ========== TESTE DO EXEMPLO PRINCIPAL: 380 ==========

    @Test
    public void testSaqueDe380_ComMenorQuantidadeDeNotas() {
        ResultadoSaque resultado = caixa.sacar(380);
        
        // 380 = 3x100 + 1x50 + 1x20 + 1x10
        assertEquals(3, resultado.getNotas100());
        assertEquals(1, resultado.getNotas50());
        assertEquals(1, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());
        assertEquals(6, resultado.getTotalNotas());
    }

    // ========== TESTE PARA ENCONTRAR A MENOR QUANTIDADE DE NOTAS ==========

    @Test
    public void testSaqueDe60_MenorQuantidadeDeNotas() {
        ResultadoSaque resultado = caixa.sacar(60);
        
        // 60 = 1x50 + 1x10 (2 notas) OU 3x20 (3 notas)
        // Algoritmo guloso pega 1x50 + 1x10
        assertEquals(0, resultado.getNotas100());
        assertEquals(1, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());
        assertEquals(2, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDe30_MenorQuantidadeDeNotas() {
        ResultadoSaque resultado = caixa.sacar(30);
        
        // 30 = 1x20 + 1x10 (2 notas) OU 3x10 (3 notas)
        // Algoritmo guloso pega 1x20 + 1x10
        assertEquals(0, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(1, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());
        assertEquals(2, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDe110_MenorQuantidadeDeNotas() {
        ResultadoSaque resultado = caixa.sacar(110);
        
        // 110 = 1x100 + 1x10 (2 notas)
        assertEquals(1, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(1, resultado.getNotas10());
        assertEquals(2, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDe40_MenorQuantidadeDeNotas() {
        ResultadoSaque resultado = caixa.sacar(40);
        
        // 40 = 2x20 (2 notas) OU 1x20 + 2x10 (3 notas) OU 4x10 (4 notas)
        // Algoritmo guloso pega 2x20
        assertEquals(0, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(2, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        assertEquals(2, resultado.getTotalNotas());
    }

    // ========== TESTES COM MOCKITO (REGISTRO DE TRANSAÇÕES) ==========

    @Test
    public void testSaqueRegistranoTransacao() {
        int valor = 100;
        caixa.sacar(valor);
        
        // Verifica se o registro de transações foi chamado
        verify(registroTransacoes, times(1)).registrarSaque(valor);
    }

    @Test
    public void testMultiplosSaquesRegistramTransacoes() {
        caixa.sacar(100);
        caixa.sacar(50);
        caixa.sacar(380);
        
        verify(registroTransacoes, times(1)).registrarSaque(100);
        verify(registroTransacoes, times(1)).registrarSaque(50);
        verify(registroTransacoes, times(1)).registrarSaque(380);
    }

    // ========== TESTES DE EDGE CASES ==========

    @Test
    public void testSaqueDe1000() {
        ResultadoSaque resultado = caixa.sacar(1000);
        
        assertEquals(10, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        assertEquals(10, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDe500() {
        ResultadoSaque resultado = caixa.sacar(500);
        
        // 500 = 5x100
        assertEquals(5, resultado.getNotas100());
        assertEquals(0, resultado.getNotas50());
        assertEquals(0, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        assertEquals(5, resultado.getTotalNotas());
    }

    @Test
    public void testSaqueDe90() {
        ResultadoSaque resultado = caixa.sacar(90);
        
        // 90 = 1x50 + 2x20 (3 notas)
        assertEquals(0, resultado.getNotas100());
        assertEquals(1, resultado.getNotas50());
        assertEquals(2, resultado.getNotas20());
        assertEquals(0, resultado.getNotas10());
        assertEquals(3, resultado.getTotalNotas());
    }

    @Test
    public void testResultadoSaqueToString() {
        ResultadoSaque resultado = new ResultadoSaque(2, 1, 3, 1);
        String expected = "R$ 100: 2 | R$ 50: 1 | R$ 20: 3 | R$ 10: 1 | Total de notas: 7";
        assertEquals(expected, resultado.toString());
    }
}
