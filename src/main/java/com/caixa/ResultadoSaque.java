package com.caixa;

/**
 * Classe que representa o resultado do saque com as notas usadas
 */
public class ResultadoSaque {
    private int notas100;
    private int notas50;
    private int notas20;
    private int notas10;

    public ResultadoSaque(int notas100, int notas50, int notas20, int notas10) {
        this.notas100 = notas100;
        this.notas50 = notas50;
        this.notas20 = notas20;
        this.notas10 = notas10;
    }

    public int getNotas100() {
        return notas100;
    }

    public int getNotas50() {
        return notas50;
    }

    public int getNotas20() {
        return notas20;
    }

    public int getNotas10() {
        return notas10;
    }

    public int getTotalNotas() {
        return notas100 + notas50 + notas20 + notas10;
    }

    @Override
    public String toString() {
        return String.format("R$ 100: %d | R$ 50: %d | R$ 20: %d | R$ 10: %d | Total de notas: %d",
                notas100, notas50, notas20, notas10, getTotalNotas());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ResultadoSaque that = (ResultadoSaque) o;

        if (notas100 != that.notas100) return false;
        if (notas50 != that.notas50) return false;
        if (notas20 != that.notas20) return false;
        return notas10 == that.notas10;
    }

    @Override
    public int hashCode() {
        int result = notas100;
        result = 31 * result + notas50;
        result = 31 * result + notas20;
        result = 31 * result + notas10;
        return result;
    }
}
