package com.caixa;

/**
 * Interface para registrar transações de saque
 */
public interface RegistroTransacoes {
    void registrarSaque(int valor);
    int obterUltimoSaque();
}
