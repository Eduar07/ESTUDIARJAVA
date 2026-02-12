package com.eduar.Encapsulamiento.ModificadorPrivated.SistemaEscolar.academicos;

public class Estudiante {
    private String nombre;
    private double notaFinal;

    public Estudiante(String nombre, double notaFinal) {
        this.nombre = nombre;
        setNotaFinal(notaFinal);
    }

    public String getNombre() {
        return nombre;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double nota) {
        if (nota > 0 && nota < 5) {
            this.notaFinal = nota;
        } else {
            System.out.println("-- ERROR: la nota " + nota + " es invalido se asignarà  0.0");
            this.notaFinal = 0.0;
        }

    }

}
