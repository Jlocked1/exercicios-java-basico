public record Retangulo(double altura, double base) implements FormaGeometrica {

    @Override
    public double getArea() {
        return base*altura;
    }
}
