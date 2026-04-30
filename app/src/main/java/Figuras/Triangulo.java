package Figuras;

// Clase abstracta Triángulo
abstract class Triangulo extends Figura {
    protected float base, altura;

    public Triangulo(String nombre, float base, float altura) {
        super(nombre);
        this.base = base;
        this.altura = altura;
    }

    public boolean existeTriangulo(float a, float b, float c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }
}