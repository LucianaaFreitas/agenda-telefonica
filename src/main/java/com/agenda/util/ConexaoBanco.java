package com.agenda.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Responsavel por abrir a conexao com o banco de dados MySQL.
 * Ajuste URL, USUARIO e SENHA conforme a sua instalacao local.
 */
public class ConexaoBanco {

    private static final String HOST =
            System.getenv().getOrDefault("DB_HOST", "localhost");
    private static final String URL =
            "jdbc:mysql://" + HOST + ":3306/agenda_telefonica?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    /**
     * Abre e retorna uma nova conexao com o banco.
     * @return Connection ativa
     * @throws SQLException caso a conexao falhe (driver ausente, credenciais erradas, etc.)
     */
    public static Connection conectar() throws SQLException {
        try {
            // Garante que o driver do MySQL seja carregado.
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do MySQL nao encontrado no classpath.", e);
        }
    }
}
