public class ChequeEspecial {
    private double limiteTotal;
    private double valorUtilizado;
    private double valorTaxaPendente;

    public ChequeEspecial(double valorDepositoInicial) {
        definirLimiteInicial(valorDepositoInicial);
    }

    private void definirLimiteInicial(double valorDepositoInicial) {
        if (valorDepositoInicial <= 500) {
            this.limiteTotal = 50;
        } else {
            this.limiteTotal = valorDepositoInicial * 0.5;
        }
    }

    public double getLimiteTotal() {
        return limiteTotal;
    }

    public double getValorUtilizado() {
        return valorUtilizado;
    }

    public double getValorTaxaPendente() {
        return valorTaxaPendente;
    }

    public double getValorDisponivel() {
        return limiteTotal - valorUtilizado;
    }

    public boolean estaEmUso() {
        return valorUtilizado > 0;
    }

    public boolean podeUtilizar(double valorSolicitado) {
        return valorSolicitado > 0 && valorSolicitado <= getValorDisponivel();
    }

    public boolean utilizarValor(double valorSolicitado) {
        if (!podeUtilizar(valorSolicitado)) {
            return false;
        }

        valorUtilizado += valorSolicitado;
        valorTaxaPendente += valorSolicitado * 0.2;
        return true;
    }

    public double usarDepositoParaQuitarDebito(double valorDepositado) {
        if (valorDepositado <= 0) {
            return 0;
        }

        double valorRestanteDoDeposito = valorDepositado;

        if (valorTaxaPendente > 0) {
            if (valorRestanteDoDeposito >= valorTaxaPendente) {
                valorRestanteDoDeposito -= valorTaxaPendente;
                valorTaxaPendente = 0;
            } else {
                valorTaxaPendente -= valorRestanteDoDeposito;
                return 0;
            }
        }

        if (valorUtilizado > 0) {
            if (valorRestanteDoDeposito >= valorUtilizado) {
                valorRestanteDoDeposito -= valorUtilizado;
                valorUtilizado = 0;
            } else {
                valorUtilizado -= valorRestanteDoDeposito;
                return 0;
            }
        }

        return valorRestanteDoDeposito;
    }
}