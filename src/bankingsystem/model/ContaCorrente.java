package bankingsystem.model;

public class ContaCorrente extends Conta {

    private static final double TAXA = 5.0;

    public ContaCorrente(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public boolean sacar(double valor) {
        double total = valor + TAXA;

        if (total <= saldo) {
            saldo -= total;
            return true;
        }
        return false;
    }
}