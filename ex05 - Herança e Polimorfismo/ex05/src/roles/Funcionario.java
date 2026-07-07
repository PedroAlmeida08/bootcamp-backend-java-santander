package roles;

public sealed class Funcionario permits Gerente, Vendedor, Atendente{

    private String nome;
    private String email;
    private String senha;
    private boolean isAdm;
    private boolean logado = false;

    public Funcionario(String nome, String email, String senha, boolean isAdm) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.isAdm = isAdm;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void alterarSenha(String novaSenha) {
        this.senha = novaSenha;
        System.out.println("Senha alterada");
    }

    public Boolean getAdm() {
        return isAdm;
    }

    public boolean isLogado() {
        return logado;
    }

    public void login() {
        this.logado = true;
        System.out.println("Login realizado");
    }

    public void logoff() {
        this.logado = false;
        System.out.println("Logoff realizado");
    }

    public void alterarDados() {
        System.out.println("Dados alterados");
    }
}
