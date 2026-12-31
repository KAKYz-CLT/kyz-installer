package br.com.kakyz.infrastructure.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.com.kakyz.domain.Aplicativo;
import br.com.kakyz.domain.enums.Origem;
import br.com.kakyz.repository.AplicativoRepository;

public class SQLiteAplicativoRepository implements AplicativoRepository {

    private final SQLiteConnectionFactory sqLiteConnectionFactory;

    public SQLiteAplicativoRepository (SQLiteConnectionFactory sqLiteConnectionFactory) {
        this.sqLiteConnectionFactory = sqLiteConnectionFactory;
    }

    @Override
    public void adicionar(Aplicativo aplicativo) {
        try (
            Connection conexao = sqLiteConnectionFactory.conectar();
            PreparedStatement comando = conexao.prepareStatement(
                "INSERT INTO aplicativos (nome, url, origem, dominio) VALUES (?, ?, ?, ?)"
            )

        ) {
            comando.setString(1, aplicativo.getNome());
            comando.setString(2, aplicativo.getUrl());
            comando.setString(3, aplicativo.getOrigem().name());
            comando.setString(4, aplicativo.getDominio());
            comando.executeUpdate();
            
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao cadastrar o aplicativo no banco de dados.", erro);
        }
        
    }

    @Override
    public boolean atualizar(String dominioAntigo, Aplicativo aplicativo) {
        try (
            Connection conexao = sqLiteConnectionFactory.conectar();
            PreparedStatement comando = conexao.prepareStatement("UPDATE aplicativos SET nome = ?, url = ?, origem = ?, dominio = ? WHERE dominio = ?");
        ) {
            comando.setString(1, aplicativo.getNome());
            comando.setString(2, aplicativo.getUrl());
            comando.setString(3, aplicativo.getOrigem().name());
            comando.setString(4, aplicativo.getDominio());
            comando.setString(5, dominioAntigo);
            return comando.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao atualizar um aplicativo no banco de dados", erro);
        }
        
    }

    @Override
    public Optional<Aplicativo> buscarPorDominio(String dominio) {
        
        try (
            Connection conexao = sqLiteConnectionFactory.conectar();
            PreparedStatement comando = conexao.prepareStatement(
                "SELECT nome, url, origem, dominio FROM aplicativos WHERE dominio = ?"
            )
            
        ) {
            comando.setString(1, dominio);
            
            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {
                    String nome = resultado.getString("nome");
                    String url = resultado.getString("url");
                    Origem origem = Origem.valueOf(resultado.getString("origem"));
                    String dominioAplicativo = resultado.getString("dominio");

                    return Optional.of(new Aplicativo(nome, url, origem, dominioAplicativo));

                } else {
                    return Optional.empty();
                }
            }
            
            
            
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao buscar um aplicativo pelo dominio no banco de dados", erro);
        }
    }

    @Override
    public List<Aplicativo> listar() {
        List<Aplicativo> aplicativos = new ArrayList<>();

        try (
            Connection conexao = sqLiteConnectionFactory.conectar();
            PreparedStatement comando = conexao.prepareStatement(
                "SELECT nome, url, origem, dominio FROM aplicativos;"
            );
            ResultSet resultado = comando.executeQuery()

        ) {
            while (resultado.next()) {
                String nome = resultado.getString("nome");
                String url = resultado.getString("url");
                Origem origem = Origem.valueOf(resultado.getString("origem"));
                String dominio = resultado.getString("dominio");

                aplicativos.add(new Aplicativo(nome, url, origem, dominio));
            }

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao listar os aplicativos do banco de dados.", erro);
        }
        return aplicativos;
    }

    @Override
    public boolean remover(String dominio) {
       try (
        Connection conexao = sqLiteConnectionFactory.conectar();
        PreparedStatement comando = conexao.prepareStatement("DELETE FROM aplicativos WHERE dominio = ?")

    ) {
        comando.setString(1, dominio);
        return comando.executeUpdate() > 0;

    } catch (SQLException erro) {
        throw new RuntimeException("Erro ao remover aplicativo do banco de dados", erro);
    }
        
    }
    

    
}
