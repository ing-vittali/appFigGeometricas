package Figuras;

// Trapecio
class Trapecio extends Figura {
    protected float baseMayor, baseMenor, altura;

    public Trapecio(float baseMayor, float baseMenor, float altura) {
        super("Trapecio");
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
        this.altura = altura;
    }

    public float calcularArea() {
        return ((baseMayor + baseMenor) * altura) / 2;
    }

    public float calcularPerimetro() {
        // Asumiendo trapecio isósceles
        float lado = (float) Math.sqrt(Math.pow((baseMayor - baseMenor) / 2, 2) + Math.pow(altura, 2));
        return baseMayor + baseMenor + 2 * lado;
    }
}
