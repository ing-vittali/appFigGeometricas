package Figuras;

// Triángulo escaleno
class TrianguloEscaleno extends Triangulo {
    private float ladoA, ladoB, ladoC;

    public TrianguloEscaleno(float a, float b, float c) {
        super("Triángulo Escaleno", a, 0);
        this.ladoA = a;
        this.ladoB = b;
        this.ladoC = c;
    }

    public float calcularArea() {
        float s = calcularPerimetro() / 2;
        return (float) Math.sqrt(s * (s - ladoA) * (s - ladoB) * (s - ladoC));
    }

    public float calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }
}