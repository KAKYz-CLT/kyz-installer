package br.com.kakyz.repository;
import java.util.List;
import java.util.Optional;

import br.com.kakyz.domain.Aplicativo;

public interface AplicativoRepository {

    void adicionar(Aplicativo aplicativo);
    boolean atualizar(String nomeAntigo, Aplicativo aplicativo);
    Optional<Aplicativo> buscarPorDominio(String dominio);
    List<Aplicativo> listar();
    boolean remover(String dominio);

}
