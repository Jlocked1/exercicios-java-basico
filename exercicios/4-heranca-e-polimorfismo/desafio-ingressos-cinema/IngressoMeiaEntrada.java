public class IngressoMeiaEntrada extends Ingresso {

    private double valor;

    @Override
    public double getValor() {
        return valor;
    }

    @Override
    public void setValor(double valor) {
        this.valor = valor/2;
    }
}
