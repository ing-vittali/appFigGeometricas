package Figuras;

// Triángulo rectángulo
class TrianguloRectangulo extends Triangulo {
    private float catetoA, catetoB, hipotenusa;

    public TrianguloRectangulo(float a, float b) {
        super("Triángulo Rectángulo", a, b);
        this.catetoA = a;
        this.catetoB = b;
        this.hipotenusa = (float) Math.sqrt(a*a + b*b);
    }

    public float calcularArea() {
        return (catetoA * catetoB) / 2;
    }

    public float calcularPerimetro() {
        return catetoA + catetoB + hipotenusa;
    }
}
