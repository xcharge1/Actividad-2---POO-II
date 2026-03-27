
package com.mycompany.actividad;

public class Menu{
    public static void main(String[] args) {
        
        Punto punto1 = new Punto(0, 0);
        Punto punto2 = new Punto(1, 0);
        Punto punto3 = new Punto(0, 1);

        Triangulo triangulo1 = new Triangulo(punto1, punto2, punto3);
        Triangulo triangulo2 = new Triangulo();

        SuperficiePlana listaFiguras = new SuperficiePlana();
        listaFiguras.agregarFigura(triangulo1);
        listaFiguras.agregarFigura(triangulo2);

        System.out.println("== Areas ==");
        double[] areas = listaFiguras.mostrarAreas();
        for (int i = 0; i < areas.length; i++) {
            System.out.println("Figura " + (i+1) + ": " + areas[i]);
        }
        
        System.out.println();
        System.out.println("== Analisis ==");
        java.util.List<FiguraGeometrica> lista = listaFiguras.getFigurasGeometricas();
        for (int i = 0; i < lista.size(); i++) {
            FiguraGeometrica figura = lista.get(i);
            System.out.println("Figura: " + (i+1) + ": " + figura.toString());
            System.out.println("Area: " + figura.calcularAreaFigura());
            System.out.println("Regular: " + figura.esRegular());
            System.out.println();
        }

    }
}