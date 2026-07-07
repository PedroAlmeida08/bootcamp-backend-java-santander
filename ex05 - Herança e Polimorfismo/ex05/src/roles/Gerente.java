
package roles;

public non-sealed class Gerente extends Funcionario {

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }

    public void gerarRelatorioFinanceiro(){
        System.out.println("Relatório Gerado");
    }

   public void consultarVendas() {
       System.out.println("Vendas Consultadas");
    }
}
