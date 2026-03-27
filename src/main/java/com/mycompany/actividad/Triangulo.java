
package com.mycompany.actividad;

// Pregunta 1B
public class Triangulo extends FiguraGeometrica {
    
    private Punto punto1;
    private Punto punto2;
    private Punto punto3;
    
    // Pregunta 3B
    public Triangulo() {
        super("Triangulo");
        this.punto1 = new Punto();
        this.punto2 = new Punto(1, 0);
        this.punto3 = new Punto(0, 1);
    }
    
    public Triangulo(Punto punto1, Punto punto2, Punto punto3) {
        super("Triangulo");
        this.punto1 = punto1;
        this.punto2 = punto2;
        this.punto3 = punto3;
    }
    
    // Pregunta 3C
    public Punto getPunto1() {
        return punto1;
    }

    public void setPunto1(Punto punto1) {
        this.punto1 = punto1;
    }

    public Punto getPunto2() {
        return punto2;
    }

    public void setPunto2(Punto punto2) {
        this.punto2 = punto2;
    }

    public Punto getPunto3() {
        return punto3;
    }

    public void setPunto3(Punto punto3) {
        this.punto3 = punto3;
    }
    
    // Pregunta 3D
    @Override
    public double calcularAreaFigura() {
        int x1 = punto1.getCoordenadaX();
        int y1 = punto1.getCoordenadaY();
        int x2 = punto2.getCoordenadaX();
        int y2 = punto2.getCoordenadaY();
        int x3 = punto3.getCoordenadaX();
        int y3 = punto3.getCoordenadaY();

        double determinante = x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2);

        return Math.abs(determinante / 2.0);
    }
    
    @Override
    public boolean esRegular() {
        double lado1 = punto1.calcularDistancia(punto2);
        double lado2 = punto2.calcularDistancia(punto3);
        double lado3 = punto3.calcularDistancia(punto1);
        
        return lado1 == lado2 && lado2 == lado3;
    }
    
    // Pregunta 3A
    @Override
    public String toString() {
        return "Triangulo: " + getNombre() + " tiene 3 Puntos:\n" +
               getPunto1().toString() + "," + "\n" +
               getPunto2().toString() + "," + "\n" +
               getPunto3().toString();
    }
    
}