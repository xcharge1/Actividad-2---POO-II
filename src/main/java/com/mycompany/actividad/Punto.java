
package com.mycompany.actividad;

// Pregunta 1A
public class Punto {
    
    private int coordenadaX;
    private int coordenadaY;
    
    // Pregunta 2B
    public Punto() {
        this.coordenadaX = 0;
        this.coordenadaY = 0;
    }

    public Punto(int coordenadaX, int coordenadaY) {
        this.coordenadaX = coordenadaX;
        this.coordenadaY = coordenadaY;
    }

    // Pregunta 2C
    public int getCoordenadaX() {
        return coordenadaX;
    }

    public void setCoordenadaX(int coordenadaX) {
        this.coordenadaX = coordenadaX;
    }

    public int getCoordenadaY() {
        return coordenadaY;
    }

    public void setCoordenadaY(int coordenadaY) {
        this.coordenadaY = coordenadaY;
    }
    
    // Pregunta 2D
    public double calcularDistancia() {
        Punto puntoOrigen = new Punto(0, 0);
        return calcularDistancia(puntoOrigen);
    }
    
    public double calcularDistancia(Punto puntoNuevo) {
        int distanciaX = this.coordenadaX - puntoNuevo.getCoordenadaX();
        int distanciaY = this.coordenadaY - puntoNuevo.getCoordenadaY();
        return Math.sqrt(distanciaX * distanciaX + distanciaY * distanciaY);
    }

    // Pregunta 2A
    @Override
    public String toString() {
        return "El punto tiene las siguientes coordenadas: " + coordenadaX + "," + coordenadaY;
    }
     
}