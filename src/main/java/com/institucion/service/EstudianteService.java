package com.institucion.service;

import com.institucion.model.Estudiante;
import com.institucion.repository.EstudianteRepository;
import com.institucion.util.Validador;

public class EstudianteService {

    private EstudianteRepository repository;

    public EstudianteService(EstudianteRepository repository) {
        this.repository = repository;
    }

    // Registrar estudiante
    public void registrarEstudiante(Estudiante estudiante) {

        repository.guardar(estudiante);

        System.out.println("Estudiante registrado correctamente");
    }

    // Registrar calificaciones
    public void agregarNota(String codigo, double nota) {

        Estudiante estudiante = repository.buscarPorCodigo(codigo);

        // Validar si existe el estudiante
        if (estudiante == null) {

            System.out.println("El estudiante no existe");
            return;
        }

        // Validar rango de nota
        if (Validador.validarNota(nota)) {

            estudiante.agregarCalificacion(nota);

            System.out.println("Nota agregada correctamente");

        } else {

            System.out.println("La nota está fuera del rango permitido");
        }
    }

    // Calcular promedio
    public double calcularPromedio(Estudiante estudiante) {

        double suma = 0;

        for (double nota : estudiante.getCalificaciones()) {

            suma += nota;
        }

        return suma / estudiante.getCalificaciones().size();
    }

    // Estado académico
    public String estadoAcademico(Estudiante estudiante) {

        double promedio = calcularPromedio(estudiante);

        if (promedio < 3.0) {

            return "En riesgo";
        }

        return "Aprobado";
    }

    // Consultar estudiante
    public Estudiante consultarEstudiante(String codigo) {

        Estudiante estudiante = repository.buscarPorCodigo(codigo);

        if (estudiante == null) {

            System.out.println("El estudiante no existe");
        }

        return estudiante;
    }
}