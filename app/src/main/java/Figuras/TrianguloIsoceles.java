package Figuras;

// Triángulo isósceles
class TrianguloIsosceles extends Triangulo {
    private float ladosIguales, ladoDesigual;

    public TrianguloIsosceles(float ladosIguales, float ladoDesigual, float altura) {
        super("Triángulo Isósceles", ladoDesigual, altura);
        this.ladosIguales = ladosIguales;
        this.ladoDesigual = ladoDesigual;
    }

    public float calcularArea() {
        return (base * altura) / 2;
    }

    public float calcularPerimetro() {
        return 2 * ladosIguales + ladoDesigual;
    }
}
