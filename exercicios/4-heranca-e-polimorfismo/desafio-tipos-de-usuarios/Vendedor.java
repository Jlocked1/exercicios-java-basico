public class Vendedor extends Usuarios {

    private int qtdVendas;

    public Vendedor() {
        super(false);
    }

    public void realizarVenda() {
        this.qtdVendas++;
        System.out.println("Venda realizada com sucesso!");
    }

    public int consultarVendas() {
        return this.qtdVendas;
    }
}
