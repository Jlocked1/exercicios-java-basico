public class Atendente extends Usuarios {

    private double valorEmCaixa;

    public Atendente() {
        super(false);
    }

    public void receberPagamentos(double valorRecebido) {
        this.valorEmCaixa += valorRecebido;
        System.out.println("Pagamento recebido!");
    }

    public void fecharCaixa() {
        System.out.println("Valor em caixa: "+this.valorEmCaixa);
    }

    public double getValorEmCaixa() {
        return valorEmCaixa;
    }
}
