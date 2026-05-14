package com.institucion;

import com.institucion.model.Estudiante;
import com.institucion.repository.EstudianteRepository;
import com.institucion.service.EstudianteService;

public class Main {

    public static void main(String[] args) {

        EstudianteRepository repository = new EstudianteRepository();

        EstudianteService service = new EstudianteService(repository);

        Estudiante estudiante1 = new Estudiante(
                "1001",
                "Juan Perez",
                "Ingeniería"
        );

        service.registrarEstudiante(estudiante1);

        service.agregarNota(estudiante1, 4.5);
        service.agregarNota(estudiante1, 3.8);
        service.agregarNota(estudiante1, 2.5);

        double promedio = service.calcularPromedio(estudiante1);

        System.out.println("Promedio: " + promedio);

        System.out.println("Estado: " +
                service.estadoAcademico(estudiante1));

        // Consultar Estudiante
        Estudiante encontrado = service.consultarEstudiante("1001");

        if (encontrado != null) {

            System.out.println("Código: " + encontrado.getCodigo());

            System.out.println("Nombre: " +
                    encontrado.getNombreCompleto());

            System.out.println("Programa: " +
                    encontrado.getGradoPrograma());

            System.out.println("Notas: " +
                    encontrado.getCalificaciones());
        }

        // Estudiante que no existe
        service.consultarEstudiante("9999");
    }
}