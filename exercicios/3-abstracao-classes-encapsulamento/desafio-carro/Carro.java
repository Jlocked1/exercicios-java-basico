public class Carro {

    private int velocidade = 0;
    private int marchas = 0;
    private boolean ligarDesligar = false;

    public boolean getLigarDesligar() {
        return ligarDesligar;
    }

    public void setLigarDesligar(boolean ligarDesligar) {
        this.ligarDesligar = ligarDesligar;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public int getMarchas() {
        return marchas;
    }

    public void setMarchas(int marchas) {
        this.marchas = marchas;
    }
}
