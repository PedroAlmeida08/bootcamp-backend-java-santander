package roles;

public non-sealed class Vendedor extends Funcionario {

    private int qtdVendas;

    public Vendedor (String nome, String email, String senha){
        this(nome, email, senha, 0);
    }

    public Vendedor (String nome, String email, String senha, int qdtVendas){
        super(nome, email, senha, false);
        this.qtdVendas = qdtVendas;
    }

    public int consultarVendas() {
        return qtdVendas;
    }

    public int getQtdVendas() {
        return qtdVendas;
    }

    public void setQtdVendas(int qtdVendas) {
        this.qtdVendas = qtdVendas;
    }

    public void realizarVenda() {
        qtdVendas++;
    }
}

