package com.agenda.app;

import com.agenda.dao.ContatoDAO;
import com.agenda.model.Contato;

import java.sql.SQLException;
import java.util.List;

/**
 * Classe responsavel pelo gerenciamento dos contatos.
 * Expoe os metodos solicitados no enunciado e delega a persistencia ao DAO.
 *
 * Excecoes de regra de negocio (ex.: contato inexistente, duplicado) sao
 * lancadas como IllegalArgumentException/IllegalStateException para serem
 * tratadas na camada de interface (AgendaTeste).
 */
public class AgendaTelefonica {

    private final ContatoDAO dao = new ContatoDAO();

    /**
     * Adiciona um novo contato a agenda.
     * Impede a insercao de contato duplicado (mesmo nome).
     */
    public void adicionarContato(Contato contato) throws SQLException {
        if (contato == null) {
            throw new IllegalArgumentException("Contato nao pode ser nulo.");
        }
        if (contato.getNome() == null || contato.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do contato e obrigatorio.");
        }
        if (dao.buscarPorNome(contato.getNome()) != null) {
            throw new IllegalStateException(
                    "Ja existe um contato cadastrado com o nome '" + contato.getNome() + "'.");
        }
        dao.inserir(contato);
    }

    /**
     * Remove um contato da agenda pelo nome.
     * Lanca excecao caso o contato nao exista.
     */
    public void removerContato(String nome) throws SQLException {
        validarNome(nome);
        int linhas = dao.remover(nome);
        if (linhas == 0) {
            throw new IllegalArgumentException(
                    "Nenhum contato encontrado com o nome '" + nome + "'.");
        }
    }

    /**
     * Atualiza telefone e email de um contato existente.
     * Lanca excecao caso o contato nao exista.
     */
    public void atualizarContato(String nome, String novoTelefone, String novoEmail) throws SQLException {
        validarNome(nome);
        int linhas = dao.atualizar(nome, novoTelefone, novoEmail);
        if (linhas == 0) {
            throw new IllegalArgumentException(
                    "Nenhum contato encontrado com o nome '" + nome + "'.");
        }
    }

    /**
     * Busca e retorna um contato da agenda pelo nome.
     * Lanca excecao caso o contato nao exista.
     */
    public Contato buscarContato(String nome) throws SQLException {
        validarNome(nome);
        Contato contato = dao.buscarPorNome(nome);
        if (contato == null) {
            throw new IllegalArgumentException(
                    "Nenhum contato encontrado com o nome '" + nome + "'.");
        }
        return contato;
    }

    /**
     * Lista todos os contatos armazenados na agenda.
     */
    public List<Contato> listarContatos() throws SQLException {
        return dao.listarTodos();
    }

    private void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome informado e invalido.");
        }
    }
}
