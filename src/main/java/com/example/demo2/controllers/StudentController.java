package com.example.demo2.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.demo2.models.Student;
import com.example.demo2.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/student")
@RestController
@CrossOrigin(origins = {"http://localhost:4200", "https://jdka-suburbio.github.io", "http://localhost:5173"})
@Tag(name = "Estudiantes", description = "Controlador para gestionar las operaciones CRUD de estudiantes")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    @Operation(
            summary = "Obtener todos los estudiantes",
            tags = {"Estudiantes"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de estudiantes recuperada exitosamente")
            }
    )
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar estudiante por ID",
            tags = {"Estudiantes"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Estudiante encontrado"),
                    @ApiResponse(responseCode = "404", description = "Estudiante no encontrado")
            }
    )
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
            summary = "Registrar un nuevo estudiante",
            tags = {"Estudiantes"},
            responses = {
                    @ApiResponse(responseCode = "201", description = "Estudiante creado con éxito"),
                    @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
            }
    )
    public ResponseEntity<String> createStudent(@RequestBody Student student) {
        try {
            if (student == null) {
                return ResponseEntity.badRequest().body("Error: La información del estudiante es inválida o está vacía.");
            }
            Student nuevoEstudiante = studentService.createStudent(student);
            if (nuevoEstudiante == null || nuevoEstudiante.getId() == null) {
                return ResponseEntity.badRequest().body("Error: Fallo al intentar registrar al estudiante.");
            }
            return ResponseEntity.status(201).body("Registro exitoso. ID del estudiante: " + nuevoEstudiante.getId());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Ocurrió un error inesperado: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Actualizar datos de un estudiante",
            tags = {"Estudiantes"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Estudiante actualizado correctamente"),
                    @ApiResponse(responseCode = "404", description = "No se encontró el estudiante")
            }
    )
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student estudianteActualizado = studentService.updateStudent(id, student);
        if (estudianteActualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(estudianteActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar un estudiante",
            tags = {"Estudiantes"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Estudiante eliminado"),
                    @ApiResponse(responseCode = "404", description = "Estudiante no encontrado")
            }
    )
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        if (studentService.deleteStudent(id)) {
            return ResponseEntity.ok("El estudiante ha sido eliminado del sistema.");
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/code/{studentCode}")
    @Operation(
            summary = "Buscar por código de estudiante",
            tags = {"Estudiantes"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Estudiante encontrado"),
                    @ApiResponse(responseCode = "404", description = "No encontrado")
            }
    )
    public ResponseEntity<Student> getByStudentCode(@PathVariable String studentCode) {
        Optional<Student> student = studentService.findByStudentCode(studentCode);
        return student.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/career/{careerId}")
    @Operation(
            summary = "Listar estudiantes por carrera",
            tags = {"Estudiantes"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista recuperada")
            }
    )
    public ResponseEntity<List<Student>> getStudentsByCareer(@PathVariable Long careerId) {
        return ResponseEntity.ok(studentService.findByCareer(careerId));
    }
}
