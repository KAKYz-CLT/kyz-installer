package br.com.kakyz.infrastructure.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

public class SQLiteConnectionFactory {
    
    private static final String URL_CONEXAO = "jdbc:sqlite:data/kyz-installer.db";

    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL_CONEXAO);
    }

    
}
