
public class Conta {
    private Cliente titular;
    private Banco banco;
    private double saldo;
    private ChequeEspecial chequeEspecial;

    public Conta(Cliente titular, Banco banco, double valorDepositoInicial, boolean desejaChequeEspecial) {
        this.titular = titular;
        this.banco = banco;

        if (valorDepositoInicial > 0) {
            this.saldo = valorDepositoInicial;
        } else {
            this.saldo = 0;
        }

        if (desejaChequeEspecial) {
            this.chequeEspecial = new ChequeEspecial(this.saldo);
        }
    }

    public boolean depositar(double valorDepositado) {
        // Usuário informa valor inválido
        if (valorDepositado <= 0) {
            return false;
        }

        double valorRestante = valorDepositado;

        // Usa valor depositado para quitar débito de cheque especial
        if (chequeEspecial != null) {
            valorRestante = chequeEspecial.usarDepositoParaQuitarDebito(valorDepositado);
        }

        // Realiza depósito
        saldo += valorRestante;
        return true;
    }

    public boolean sacar(double valorSolicitado) {
        // Usuário informa valor inválido
        if (valorSolicitado <= 0) {
            return false;
        }

        // Cliente deseja sacar mais do que o valor do saldo
        if (valorSolicitado > getSaldoDisponivelTotal()) {
            return false;
        }

        // Realiza saque
        if (valorSolicitado <= saldo) {
            saldo -= valorSolicitado;
            return true;
        }

        // Usa cheque especial
        double valorRestante = valorSolicitado - saldo;
        saldo = 0;

        if (chequeEspecial != null) {
            chequeEspecial.utilizarValor(valorRestante);
            return true;
        }

        return false;
    }

    public boolean pagarBoleto(double valorBoleto) {
        return sacar(valorBoleto);
    }

    public boolean estaUsandoChequeEspecial() {
        return chequeEspecial != null && chequeEspecial.estaEmUso();
    }

    public boolean possuiChequeEspecial() {
        return chequeEspecial != null;
    }

    public double getSaldoDisponivelTotal() {
        return saldo + getValorDisponivelChequeEspecial();
    }

    public double getLimiteChequeEspecial() {
        if (chequeEspecial == null) {
            return 0;
        }
        return chequeEspecial.getLimiteTotal();
    }

    public double getValorDisponivelChequeEspecial() {
        if (chequeEspecial == null) {
            return 0;
        }
        return chequeEspecial.getValorDisponivel();
    }

    public double getValorUtilizadoChequeEspecial() {
        if (chequeEspecial == null) {
            return 0;
        }
        return chequeEspecial.getValorUtilizado();
    }

    public double getValorTaxaPendenteChequeEspecial() {
        if (chequeEspecial == null) {
            return 0;
        }
        return chequeEspecial.getValorTaxaPendente();
    }

    public Cliente getTitular() {
        return titular;
    }

    public Banco getBanco() {
        return banco;
    }

    public double getSaldo() {
        return saldo;
    }
}