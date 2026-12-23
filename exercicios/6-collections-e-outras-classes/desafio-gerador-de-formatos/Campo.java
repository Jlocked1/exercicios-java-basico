public class Campo {

    private String nome;
    private String valor;
    private TipoCampo tipo;

    public Campo(String nome, String valor, TipoCampo tipo) {
        this.nome = nome;
        this.valor = valor;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public String getValor() {
        return valor;
    }

    public TipoCampo getTipo() {
        return tipo;
    }
}
