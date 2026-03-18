package org.example.biblioteca;

public class Libro extends org.example.biblioteca.MaterialBiblioteca {

    private String genero;

    public Libro() {
    }

    public Libro(String titulo, String autor, int anio, String genero) {
        super(titulo, autor, anio);
        this.genero = genero;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Género: " + genero);
        System.out.println("----------------------");
    }
}