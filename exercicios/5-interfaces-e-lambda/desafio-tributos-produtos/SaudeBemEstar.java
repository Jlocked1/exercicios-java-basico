public record SaudeBemEstar(String nome, double valor) implements Tributavel {
    @Override
    public double getImposto() {
        return (this.valor)*0.015;
    }
}
