package Figuras;

// Círculo
class Circulo extends Figura {
    protected float radio;

    public Circulo(float radio) {
        super("Círculo");
        this.radio = radio;
    }

    public float calcularArea() {
        return (float) (Math.PI * radio * radio);
    }

    public float calcularPerimetro() {
        return (float) (2 * Math.PI * radio);
    }
}