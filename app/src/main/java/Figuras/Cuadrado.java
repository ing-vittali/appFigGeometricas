package Figuras;

// Cuadrado
class Cuadrado extends Figura {
    protected float lado;

    public Cuadrado(float lado) {
        super("Cuadrado");
        this.lado = lado;
    }

    public float calcularArea() {
        return lado * lado;
    }

    public float calcularPerimetro() {
        return 4 * lado;
    }
}