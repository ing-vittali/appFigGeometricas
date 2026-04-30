package Figuras;

// Clase abstracta base
abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract float calcularArea();
    public abstract float calcularPerimetro();

    public void imprimirInformacion() {
        System.out.println("Figura: " + nombre);
        System.out.println("Área: " + calcularArea());
        System.out.println("Perímetro: " + calcularPerimetro());
    }
}