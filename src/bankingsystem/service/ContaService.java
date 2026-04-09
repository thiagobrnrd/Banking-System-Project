package bankingsystem.service;

import bankingsystem.model.Conta;

import java.util.ArrayList;
import java.util.List;

public class ContaService {

    private List<Conta> contas = new ArrayList<>();

    public void criarConta(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    public boolean transferir(int origem, int destino, double valor) {
        Conta c1 = buscarConta(origem);
        Conta c2 = buscarConta(destino);

        if (c1 != null && c2 != null && c1.sacar(valor)) {
            c2.depositar(valor);
            return true;
        }
        return false;
    }

    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        for (Conta c : contas) {
            System.out.println("Conta: " + c.getNumero() +
                    " | Cliente: " + c.getNomeCliente() +
                    " | Saldo:  " + c.getSaldo());
        }
    }
}