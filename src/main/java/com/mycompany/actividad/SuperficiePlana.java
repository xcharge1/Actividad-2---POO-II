
package com.mycompany.actividad;

import java.util.ArrayList;
import java.util.List;

// Pregunta 1D
public class SuperficiePlana {
    
    private List<FiguraGeometrica> figurasGeometricas;

    public SuperficiePlana() {
        figurasGeometricas = new ArrayList<>();
    }

    public List<FiguraGeometrica> getFigurasGeometricas() {
        return figurasGeometricas;
    }

    public void agregarFigura(FiguraGeometrica figura) {
        figurasGeometricas.add(figura);
    }
    
    public double[] mostrarAreas() {
        int cantidad = figurasGeometricas.size();
        double[] areas = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            areas[i] = figurasGeometricas.get(i).calcularAreaFigura();
        }
        return areas;
    }
    
}