package com.institucion.model;

import java.util.ArrayList;
import java.util.List;

public class Estudiante {

    private String codigo;
    private String nombreCompleto;
    private String gradoPrograma;
    private List<Double> calificaciones;

    public Estudiante(String codigo, String nombreCompleto, String gradoPrograma) {
        this.codigo = codigo;
        this.nombreCompleto = nombreCompleto;
        this.gradoPrograma = gradoPrograma;
        this.calificaciones = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getGradoPrograma() {
        return gradoPrograma;
    }

    public List<Double> getCalificaciones() {
        return calificaciones;
    }

    public void agregarCalificacion(double nota) {
        calificaciones.add(nota);
    }
}