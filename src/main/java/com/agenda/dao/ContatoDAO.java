package com.agenda.dao;

import com.agenda.model.Contato;
import com.agenda.util.ConexaoBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) - concentra todo o acesso ao banco de dados
 * referente aos contatos. Aqui ficam, de fato, as operacoes do CRUD
 * que persistem os dados no MySQL.
 */
public class ContatoDAO {

    /**
     * CREATE - insere um novo contato no banco.
     */
    public void inserir(Contato contato) throws SQLException {
        String sql = "INSERT INTO contato (nome, telefone, email) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getTelefone());
            stmt.setString(3, contato.getEmail());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    contato.setId(rs.getInt(1));
                }
            }
        }
    }

    /**
     * READ - busca um contato pelo nome (case-insensitive).
     * Retorna null se nenhum for encontrado.
     */
    public Contato buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT id, nome, telefone, email FROM contato WHERE LOWER(nome) = LOWER(?)";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Contato(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("telefone"),
                            rs.getString("email"));
                }
            }
        }
        return null;
    }

    /**
     * READ - lista todos os contatos cadastrados, em ordem alfabetica.
     */
    public List<Contato> listarTodos() throws SQLException {
        List<Contato> contatos = new ArrayList<>();
        String sql = "SELECT id, nome, telefone, email FROM contato ORDER BY nome";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                contatos.add(new Contato(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("email")));
            }
        }
        return contatos;
    }

    /**
     * UPDATE - atualiza telefone e email de um contato existente, localizado pelo nome.
     * Retorna a quantidade de linhas afetadas (0 = nenhum contato com esse nome).
     */
    public int atualizar(String nome, String novoTelefone, String novoEmail) throws SQLException {
        String sql = "UPDATE contato SET telefone = ?, email = ? WHERE LOWER(nome) = LOWER(?)";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoTelefone);
            stmt.setString(2, novoEmail);
            stmt.setString(3, nome);
            return stmt.executeUpdate();
        }
    }

    /**
     * DELETE - remove um contato pelo nome.
     * Retorna a quantidade de linhas removidas (0 = nenhum contato com esse nome).
     */
    public int remover(String nome) throws SQLException {
        String sql = "DELETE FROM contato WHERE LOWER(nome) = LOWER(?)";
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            return stmt.executeUpdate();
        }
    }
}
