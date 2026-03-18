package org.example.biblioteca;

public class Revista extends org.example.biblioteca.MaterialBiblioteca {

    private int numeroEdicion;

    public Revista() {
    }

    public Revista(String titulo, String autor, int anio, int numeroEdicion) {
        super(titulo, autor, anio);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de edición: " + numeroEdicion);
        System.out.println("----------------------");
    }
}