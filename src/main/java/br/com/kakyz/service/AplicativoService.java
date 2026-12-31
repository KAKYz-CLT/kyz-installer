package br.com.kakyz.service;

import java.util.List;
import java.util.Optional;

import br.com.kakyz.repository.AplicativoRepository;
import br.com.kakyz.domain.Aplicativo;
import br.com.kakyz.erros.LancarEstadoInvalidoException;

public class AplicativoService {
    private final AplicativoRepository aplicativoRepository;

    public AplicativoService(AplicativoRepository aplicativoRepository) {
        this.aplicativoRepository = aplicativoRepository;
    }

    public void adicionar(Aplicativo aplicativo) {
        Optional<Aplicativo> resultado = aplicativoRepository.buscarPorDominio(aplicativo.getDominio());
        
        if (resultado.isEmpty()) {
            aplicativoRepository.adicionar(aplicativo);

        } else {
            LancarEstadoInvalidoException.lancarEstadoInvalido("Este dominio já existe");
        }
    }

    public Optional<Aplicativo>  buscarPorDominio(String dominio) {
        return aplicativoRepository.buscarPorDominio(dominio);
    }

    public List<Aplicativo> listar() {
        return aplicativoRepository.listar();
    }

    public boolean remover(String dominio) {
        return aplicativoRepository.remover(dominio);
    }
    
    public boolean atualizar(String dominioAntigo, Aplicativo aplicativo) {
        return aplicativoRepository.atualizar(dominioAntigo, aplicativo);
    }
}