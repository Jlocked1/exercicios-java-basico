public abstract class Usuarios {

    private String nome;

    private String email;

    private String senha;

    private boolean flagAdm;

    public Usuarios(boolean flagAdm) {
        this.flagAdm = flagAdm;
    }

    public void realizarLogin() {
        System.out.println("Realizando login...");
    }

    public void realizarLogoff() {
        System.out.println("Saindo da conta...");
    }

    public void alterarDados(String nome, String email) {
        setNome(nome);
        setEmail(email);
        System.out.println("Dados alterados com sucesso!");
    }

    public void alterarSenha(String password) {
        setSenha(password);
        System.out.println("Senha alterada com sucesso");
    }

    public String getNome() {
        return nome;
    }

    protected void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    protected void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
       return "********";
    }

    protected void setSenha(String senha) {
        this.senha = senha;
    }
}
