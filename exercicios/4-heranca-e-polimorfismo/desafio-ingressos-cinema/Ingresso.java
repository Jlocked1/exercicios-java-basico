public abstract class Ingresso {

    private double valor;

    private String nomeDoFilme;

    private boolean tipoDeAudio;

    public String getNomeDoFilme() {
        return nomeDoFilme;
    }

    public void setNomeDoFilme(String nomeDoFilme) {
        this.nomeDoFilme = nomeDoFilme;
    }

    public boolean isTipoDeAudio() {
        return tipoDeAudio;
    }

    public void setTipoDeAudio(boolean tipoDeAudio) {
        this.tipoDeAudio = tipoDeAudio;
    }

    public abstract double getValor();

    public abstract void setValor(double valor);

}
