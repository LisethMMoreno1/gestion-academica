package com.institucion.repository;

import com.institucion.model.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class EstudianteRepository {

    private List<Estudiante> estudiantes = new ArrayList<>();

    public void guardar(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public List<Estudiante> listar() {
        return estudiantes;
    }

    public Estudiante buscarPorCodigo(String codigo) {

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getCodigo().equals(codigo)) {
                return estudiante;
            }
        }

        return null;
    }
}