package com.eduar.SobrecargaDeMetodos;

public class Geometria {

    double lado;
    double base;
    double altura;

    public Geometria(double lado) {
        this.lado = lado;
    }

    public Geometria(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public void calcularArea() {
        if (this.lado > 0) {
            double Area = this.lado * this.lado;
            System.out.println("El area con los lados es: " + Area);
        } else if (this.base > 0 && this.altura > 0) {
            double areaCalculada = this.base * this.altura;
            System.out.println("El area del cuadraro es: " + areaCalculada);
        }
    }

    public static void main(String[] args) {
        Geometria figura = new Geometria(4);
        figura.calcularArea();
        Geometria figura2 = new Geometria(23,34);
        figura2.calcularArea();

    }
}

/*package com.eduar.SobrecargaDeMetodos;

public class Geometria {

    double base;
    double altura;

    // CONSTRUCTOR 1: Para un Cuadrado
    public Geometria(double lado) {
        // Si es un cuadrado, la base y la altura miden lo mismo que el lado
        this.base = lado;
        this.altura = lado;
    }

    // CONSTRUCTOR 2: Para un Rectángulo
    public Geometria(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public void calcularArea() {
        // Ahora el método no necesita IF, porque siempre tendrá base y altura
        double area = this.base * this.altura;
        System.out.println("El área de la figura es: " + area);
    }

    public static void main(String[] args) {
        Geometria cuadrado = new Geometria(4); // Lado 4 -> Base 4, Altura 4
        cuadrado.calcularArea();

        Geometria rectangulo = new Geometria(23, 34);
        rectangulo.calcularArea();
    }
} */