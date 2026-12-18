public class IngressoFamilia extends Ingresso {

    private double valor;

    private int qtdPessoas;

    @Override
    public double getValor() {
        return valor;
    }

    @Override
    public void setValor(double valor) {
        if(qtdPessoas > 3) {
            this.valor = valor * qtdPessoas * 0.95;
        } else {
            this.valor = valor * qtdPessoas;
        }
    }

    public int getQtdPessoas() {
        return qtdPessoas;
    }

    public void setQtdPessoas(int qtdPessoas) {
        this.qtdPessoas = qtdPessoas;
    }
}
