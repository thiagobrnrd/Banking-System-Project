package bankingsystem.view;

import bankingsystem.model.*;
import bankingsystem.service.ContaService;

import java.util.Scanner;

public class Menu {

    private ContaService service = new ContaService();
    private Scanner sc = new Scanner(System.in);
    private int numeroConta = 1;

    public void iniciar() {
        int opcao;

        do {
            System.out.println("\n1 - Criar Conta Corrente");
            System.out.println("2 - Criar Conta Poupança");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Listar Contas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> criarContaCorrente();
                case 2 -> criarContaPoupanca();
                case 3 -> depositar();
                case 4 -> sacar();
                case 5 -> transferir();
                case 6 -> service.listarContas();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    private void criarContaCorrente() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        Cliente cliente = new Cliente(nome);
        Conta conta = new ContaCorrente(numeroConta++, cliente);

        service.criarConta(conta);
        System.out.println("Conta corrente criada");
    }

    private void criarContaPoupanca() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        Cliente cliente = new Cliente(nome);
        Conta conta = new ContaPoupanca(numeroConta++, cliente);

        service.criarConta(conta);
        System.out.println("Conta poupança criada");
    }

    private void depositar() {
        System.out.print("Conta: ");
        int num = sc.nextInt();

        System.out.print("Valor: ");
        double valor = sc.nextDouble();
        sc.nextLine();

        Conta conta = service.buscarConta(num);

        if (conta != null) {
            conta.depositar(valor);
            System.out.println("Depósito realizado");
        } else {
            System.out.println("Conta não encontrada");
        }
    }

    private void sacar() {
        System.out.print("Conta: ");
        int num = sc.nextInt();

        System.out.print("Valor: ");
        double valor = sc.nextDouble();
        sc.nextLine();

        Conta conta = service.buscarConta(num);

        if (conta != null && conta.sacar(valor)) {
            System.out.println("Saque realizado");
        } else {
            System.out.println("Erro no saque");
        }
    }

    private void transferir() {
        System.out.print("Origem: ");
        int o = sc.nextInt();

        System.out.print("Destino: ");
        int d = sc.nextInt();

        System.out.print("Valor: ");
        double v = sc.nextDouble();
        sc.nextLine();

        if (service.transferir(o, d, v)) {
            System.out.println("Transferência realizada");
        } else {
            System.out.println("Erro na transferência");
        }
    }
}