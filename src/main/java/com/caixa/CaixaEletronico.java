package com.caixa;

/**
 * Classe CaixaEletronico responsável pelo saque de dinheiro
 * com a menor quantidade possível de notas
 */
public class CaixaEletronico {

    private RegistroTransacoes registroTransacoes;

    public CaixaEletronico(RegistroTransacoes registroTransacoes) {
        this.registroTransacoes = registroTransacoes;
    }

    /**
     * Realiza o saque de um valor específico usando a menor quantidade de notas
     * 
     * @param valor o valor a sacar (deve ser múltiplo de 10)
     * @return ResultadoSaque contendo a quantidade de cada nota
     * @throws IllegalArgumentException se o valor for inválido ou não puder ser formado
     */
    public ResultadoSaque sacar(int valor) {
        // Validações
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }

        if (valor % 10 != 0) {
            throw new IllegalArgumentException("Valor inválido: deve ser múltiplo de 10");
        }

        // Encontra a combinação com a menor quantidade de notas
        ResultadoSaque resultado = encontrarMenorQuantidadeNotas(valor);

        // Registra a transação
        registroTransacoes.registrarSaque(valor);

        return resultado;
    }

    /**
     * Encontra a combinação de notas com a menor quantidade total
     * Utiliza uma abordagem iterativa testando todas as possibilidades
     * 
     * @param valor o valor total
     * @return ResultadoSaque com a melhor combinação
     */
    private ResultadoSaque encontrarMenorQuantidadeNotas(int valor) {
        ResultadoSaque melhorResultado = null;
        int menorQuantidade = Integer.MAX_VALUE;

        // Tenta todas as combinações possíveis de notas
        // Máximo de notas de 100
        int max100 = valor / 100;
        
        for (int notas100 = 0; notas100 <= max100; notas100++) {
            int resto1 = valor - (notas100 * 100);

            // Máximo de notas de 50
            int max50 = resto1 / 50;
            
            for (int notas50 = 0; notas50 <= max50; notas50++) {
                int resto2 = resto1 - (notas50 * 50);

                // Máximo de notas de 20
                int max20 = resto2 / 20;
                
                for (int notas20 = 0; notas20 <= max20; notas20++) {
                    int resto3 = resto2 - (notas20 * 20);

                    // O resto deve ser preenchido com notas de 10
                    if (resto3 % 10 == 0) {
                        int notas10 = resto3 / 10;
                        int totalNotas = notas100 + notas50 + notas20 + notas10;

                        // Atualiza o melhor resultado se encontrou algo melhor
                        if (totalNotas < menorQuantidade) {
                            menorQuantidade = totalNotas;
                            melhorResultado = new ResultadoSaque(notas100, notas50, notas20, notas10);
                        }
                    }
                }
            }
        }

        // Se não encontrou resultado, lança exceção
        if (melhorResultado == null) {
            throw new IllegalArgumentException("Não é possível formar o valor: " + valor);
        }

        return melhorResultado;
    }
}
