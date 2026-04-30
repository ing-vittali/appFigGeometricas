package Figuras;

// Rectángulo
class Rectangulo extends Figura {
    protected float base, altura;

    public Rectangulo(float base, float altura) {
        super("Rectángulo");
        this.base = base;
        this.altura = altura;
    }

    public float calcularArea() {
        return base * altura;
    }

    public float calcularPerimetro() {
        return 2 * (base + altura);
    }
}

