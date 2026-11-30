package br.com.ordergateway.app;

import br.com.ordergateway.dao.ConexaoBanco;
import br.com.ordergateway.dao.OrdemGatewayDao;
import br.com.ordergateway.model.OrdemGateway;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Conectando ao banco de dados...");
        ConexaoBanco conexaoBanco = new ConexaoBanco();
        OrdemGatewayDao dao = new OrdemGatewayDao(conexaoBanco.getJdbcTemplate());

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===========================================");
            System.out.println("       GATEWAY DE ROTEAMENTO DE ORDENS     ");
            System.out.println("===========================================");
            System.out.println("1. Submeter Nova Ordem ao Gateway");
            System.out.println("2. Listar Todas as Ordens");
            System.out.println("3. Buscar Ordens por Ativo (ex: PETR4)");
            System.out.println("4. Buscar Ordens por Status (ex: VALIDADA)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("\n--- Cadastro de Nova Ordem ---");
                System.out.print("Código do Ativo (ex: PETR4, WEGE3): ");
                String ativo = scanner.nextLine().toUpperCase();

                System.out.print("Quantidade: ");
                int qtd = scanner.nextInt();

                System.out.print("Preço unitário: ");
                double preco = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Tipo da Ordem (COMPRA/VENDA): ");
                String tipo = scanner.nextLine().toUpperCase();

                System.out.print("Porta do Gateway (ex: 9800): ");
                int porta = scanner.nextInt();

                System.out.print("Limite de Slippage Máximo (ex: 0.05): ");
                double slippage = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Status do Roteamento (VALIDADA, REJEITADA, ENVIADA_PUMA): ");
                String status = scanner.nextLine().toUpperCase();

                OrdemGateway novaOrdem = new OrdemGateway(ativo, qtd, preco, tipo, porta, slippage, status);

                dao.cadastrar(novaOrdem);
                System.out.println("\nOrdem gravada com sucesso no banco! ID atribuído: " + novaOrdem.getId());

            } else if (opcao == 2) {
                System.out.println("\n--- Lista de Ordens Roteadas ---");
                List<OrdemGateway> ordens = dao.listarTodas();
                if (ordens.isEmpty()) {
                    System.out.println("Nenhuma ordem cadastrada no banco.");
                } else {
                    ordens.forEach(o -> System.out.println(o.exibirResumo()));
                }

            } else if (opcao == 3) {
                System.out.print("\nDigite o código do ativo para busca: ");
                String ativoBusca = scanner.nextLine().toUpperCase();
                List<OrdemGateway> ordensFiltradas = dao.buscarPorAtivo(ativoBusca);

                if (ordensFiltradas.isEmpty()) {
                    System.out.println("Nenhuma ordem encontrada para o ativo: " + ativoBusca);
                } else {
                    System.out.println("\nOrdens encontradas para " + ativoBusca + ":");
                    ordensFiltradas.forEach(o -> System.out.println(o.exibirResumo()));
                }

            } else if (opcao == 4) {
                System.out.print("\nDigite o status para busca: ");
                String statusBusca = scanner.nextLine().toUpperCase();
                List<OrdemGateway> ordensFiltradas = dao.buscarPorStatus(statusBusca);

                if (ordensFiltradas.isEmpty()) {
                    System.out.println("Nenhuma ordem encontrada com o status: " + statusBusca);
                } else {
                    System.out.println("\nOrdens com status " + statusBusca + ":");
                    ordensFiltradas.forEach(o -> System.out.println(o.exibirResumo()));
                }

            } else if (opcao == 0) {
                System.out.println("\nEncerrando o Gateway de Ordens...");

            } else {
                System.out.println("\nOpção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }
}