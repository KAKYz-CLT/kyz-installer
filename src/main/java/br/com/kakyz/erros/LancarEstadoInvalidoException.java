package br.com.kakyz.erros;

public class LancarEstadoInvalidoException {
    public static void lancarEstadoInvalido(String mensagem) {
        throw new IllegalStateException("[ERROR] " + mensagem);
    }
}
