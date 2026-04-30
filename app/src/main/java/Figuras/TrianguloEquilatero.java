package Figuras;

// Triángulo equilátero
class TrianguloEquilatero extends Triangulo {
    private float lado;

    public TrianguloEquilatero(float lado) {
        super("Triángulo Equilátero", lado, (float)(Math.sqrt(3)/2 * lado));
        this.lado = lado;
    }

    public float calcularArea() {
        return (float) ((Math.sqrt(3) / 4) * lado * lado);
    }

    public float calcularPerimetro() {
        return 3 * lado;
    }
}