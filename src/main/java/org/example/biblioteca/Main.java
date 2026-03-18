package org.example.biblioteca;

public class Main {
    public static void main(String[] args) {

        MaterialBiblioteca[] materiales = new MaterialBiblioteca[3];

        materiales[0] = new Libro("Maria ", "Jorge Isaacs", 1867, "Novela");
        materiales[1] = new Revista("Semana", "editorial semana", 2025, 160);
        materiales[2] = new Tesis("Desarrollo de Aplicaciones Web con Spring Boot", "Carlos Rodríguez", 2023, "Universidad de Antioquia");

        for (int i = 0; i < materiales.length; i++) {
            materiales[i].mostrarInfo();
        }
    }
}