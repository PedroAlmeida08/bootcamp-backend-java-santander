
package roles;

public non-sealed class Atendente extends Funcionario {

    private double valorEmCaixa;

    public Atendente(String nome, String email, String senha) {
        this(nome, email, senha, 0);
    }

    public Atendente(String nome, String email, String senha, double valorEmCaixa) {
        super(nome, email, senha, false);
        this.valorEmCaixa = valorEmCaixa;
    }

    public double getValorEmCaixa() {
        return valorEmCaixa;
    }

    public void setValorEmCaixa(double valorEmCaixa) {
        this.valorEmCaixa = valorEmCaixa;
    }

    public double fecharCaixa() {
        return valorEmCaixa;
    }

    public void receberPagamento(double valor) {
        this.valorEmCaixa += valor;
    }
}
