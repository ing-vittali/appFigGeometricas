package Figuras;

// Rombo
class Rombo extends Figura {
    protected float diagonalMayor, diagonalMenor;

    public Rombo(float dMayor, float dMenor) {
        super("Rombo");
        this.diagonalMayor = dMayor;
        this.diagonalMenor = dMenor;
    }

    public float calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2;
    }

    public float calcularPerimetro() {
        float lado = (float) Math.sqrt(Math.pow(diagonalMayor / 2, 2) + Math.pow(diagonalMenor / 2, 2));
        return 4 * lado;
    }
}