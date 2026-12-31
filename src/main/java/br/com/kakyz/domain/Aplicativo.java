package br.com.kakyz.domain;

import br.com.kakyz.domain.enums.Origem;
import br.com.kakyz.erros.LancarArgumentoInvalidoException;

public class Aplicativo {
    
    private String nome;
    private String url;
    private Origem origem;
    private String dominio;

    public Aplicativo (String nome, String url, Origem origem, String dominio) {
        setNome(nome);
        setUrl(url);
        setOrigem(origem);
        setDominio(dominio);
    }

    public String getNome() {
        return nome;
    }

    public String getUrl() {
        return url;
    }

    public Origem getOrigem() {
        return origem;
    }

    public String getDominio() {
        return dominio;
    }

    private void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            LancarArgumentoInvalidoException.lancarArgumentoInvalido("Parametro NOME, vazio ou nulo");
        }

        this.nome = nome;
    }

    private void setUrl(String url) {
        if(url == null || url.isBlank()) {
            LancarArgumentoInvalidoException.lancarArgumentoInvalido("Parametro URL, vazio ou nulo");

        }

        this.url = url;
    }

    private void setOrigem(Origem origem) {

        if (origem != Origem.SITE && origem != Origem.GITHUB) {
            LancarArgumentoInvalidoException.lancarArgumentoInvalido("Parametro Origem, deve ser SITE ou GITHUB");
        }

        this.origem = origem;
    }

    private void setDominio(String dominio) {
        if (dominio == null || dominio.isBlank()) {
            LancarArgumentoInvalidoException.lancarArgumentoInvalido("Parametro Dominio, vazio ou nulo");
        }

        this.dominio = dominio;
    }

}
