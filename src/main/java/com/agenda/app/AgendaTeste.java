package com.agenda.app;

import com.agenda.model.Contato;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Classe principal. Apresenta um menu de texto para o usuario interagir
 * com a agenda telefonica. Trata as excecoes para manter a aplicacao
 * estavel mesmo diante de erros de banco ou entradas invalidas.
 */
public class AgendaTeste {

    private static final AgendaTelefonica agenda = new AgendaTelefonica();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       AGENDA TELEFONICA - CRUD         ");
        System.out.println("========================================");

        boolean executando = true;
        while (executando) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> adicionar();
                case "2" -> remover();
                case "3" -> buscar();
                case "4" -> listar();
                case "5" -> {
                    executando = false;
                    System.out.println("\nEncerrando o programa. Ate logo!");
                }
                default -> System.out.println("\n>> Opcao invalida. Escolha um numero de 1 a 5.");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1 - Adicionar um novo contato");
        System.out.println("2 - Remover um contato existente");
        System.out.println("3 - Buscar um contato pelo nome");
        System.out.println("4 - Listar todos os contatos");
        System.out.println("5 - Sair do programa");
        System.out.print("Escolha uma opcao: ");
    }

    private static void adicionar() {
        try {
            System.out.print("\nNome: ");
            String nome = scanner.nextLine().trim();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine().trim();
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();

            agenda.adicionarContato(new Contato(nome, telefone, email));
            System.out.println(">> Contato adicionado com sucesso!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(">> Erro: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println(">> Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    private static void remover() {
        try {
            System.out.print("\nNome do contato a remover: ");
            String nome = scanner.nextLine().trim();

            agenda.removerContato(nome);
            System.out.println(">> Contato removido com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println(">> Erro: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println(">> Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    private static void buscar() {
        try {
            System.out.print("\nNome do contato a buscar: ");
            String nome = scanner.nextLine().trim();

            Contato contato = agenda.buscarContato(nome);
            System.out.println(">> Contato encontrado:");
            System.out.println("   " + contato);

            // Oferece a opcao de atualizar (operacao UPDATE do CRUD).
            System.out.print("Deseja atualizar este contato? (s/n): ");
            String resposta = scanner.nextLine().trim();
            if (resposta.equalsIgnoreCase("s")) {
                System.out.print("Novo telefone: ");
                String novoTelefone = scanner.nextLine().trim();
                System.out.print("Novo email: ");
                String novoEmail = scanner.nextLine().trim();
                agenda.atualizarContato(nome, novoTelefone, novoEmail);
                System.out.println(">> Contato atualizado com sucesso!");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(">> Erro: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println(">> Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }

    private static void listar() {
        try {
            List<Contato> contatos = agenda.listarContatos();
            if (contatos.isEmpty()) {
                System.out.println("\n>> Nenhum contato cadastrado.");
                return;
            }
            System.out.println("\n---------- LISTA DE CONTATOS ----------");
            for (Contato c : contatos) {
                System.out.println(c);
            }
            System.out.println("Total: " + contatos.size() + " contato(s).");

        } catch (SQLException e) {
            System.out.println(">> Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }
}
