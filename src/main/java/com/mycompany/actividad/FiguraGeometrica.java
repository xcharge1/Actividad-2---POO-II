
package com.mycompany.actividad;

// Pregunta 1C
public abstract class FiguraGeometrica {
    
    private String nombre;

    public FiguraGeometrica(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public abstract double calcularAreaFigura();
    
    public abstract boolean esRegular();

}