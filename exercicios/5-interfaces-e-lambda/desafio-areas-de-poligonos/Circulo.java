public record Circulo(double raio) implements FormaGeometrica {

    @Override
    public double getArea() {
        return Math.PI * Math.pow(raio, 2);
    }
}
