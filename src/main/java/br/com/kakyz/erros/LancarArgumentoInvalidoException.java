package br.com.kakyz.erros;

public class LancarArgumentoInvalidoException {
    public static void lancarArgumentoInvalido(String mensagem) {
        throw new IllegalArgumentException("[ERROR] "+ mensagem);
    }
}
