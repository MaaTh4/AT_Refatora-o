package org.example.ex1;

public class ClassificacaoService {

    private static final int VALOR_RARO = -9999;
    private static final int VALOR_MEDIO = 10;

    public void imprimirClassificacao(int valor) {
        String classificacao = classificarValor(valor);
        System.out.println(classificacao);
        registrarDebug(valor);
    }

    public String classificarValor(int valor) {
        if (ValorRaro(valor)) {
            return "CASO RARO";
        }

        if (ValorMedio(valor)) {
            return "MÉDIO";
        }

        if (ValorAlto(valor)) {
            return "ALTO";
        }

        return "BAIXO";
    }

    private boolean ValorRaro(int valor) {
        return valor == VALOR_RARO;
    }

    private boolean ValorMedio(int valor) {
        return valor == VALOR_MEDIO;
    }

    private boolean ValorAlto(int valor) {
        return valor > VALOR_MEDIO;
    }

    private void registrarDebug(int valor) {
        System.out.println("DEBUG: valor = " + valor);
    }
}
