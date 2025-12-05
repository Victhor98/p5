package com.example.demo2.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.demo2.models.Subject;
import com.example.demo2.services.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/subject")
@RestController
@CrossOrigin(origins = {"http://localhost:4200", "https://jdka-suburbio.github.io", "http://localhost:5173"})
@Tag(name = "Materias", description = "Controlador para la administración de materias académicas")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping
    @Operation(
            summary = "Obtener todas las materias",
            tags = {"Materias"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de materias obtenida correctamente")
            }
    )
    public ResponseEntity<List<Subject>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar materia por ID",
            tags = {"Materias"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Materia encontrada"),
                    @ApiResponse(responseCode = "404", description = "Materia no encontrada")
            }
    )
    public ResponseEntity<Subject> getSubjectById(@PathVariable Long id) {
        Optional<Subject> subject = subjectService.getSubjectById(id);
        return subject.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
            summary = "Registrar nueva materia",
            tags = {"Materias"},
            responses = {
                    @ApiResponse(responseCode = "201", description = "Materia creada exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Solicitud errónea")
            }
    )
    public ResponseEntity<String> createSubject(@RequestBody Subject subject) {
        try {
            if (subject == null) {
                return ResponseEntity.badRequest().body("Error: La información de la materia es inválida.");
            }
            Subject materiaRegistrada = subjectService.createSubject(subject);
            if (materiaRegistrada == null || materiaRegistrada.getId() == null) {
                return ResponseEntity.badRequest().body("Error: No fue posible registrar la materia.");
            }
            return ResponseEntity.status(201).body("Materia registrada con éxito. ID: " + materiaRegistrada.getId());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error interno: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Actualizar información de una materia",
            tags = {"Materias"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Materia actualizada"),
                    @ApiResponse(responseCode = "404", description = "Materia no encontrada")
            }
    )
    public ResponseEntity<Subject> updateSubject(@PathVariable Long id, @RequestBody Subject subject) {
        Subject materiaActualizada = subjectService.updateSubject(id, subject);
        if (materiaActualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(materiaActualizada);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar una materia",
            tags = {"Materias"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Materia eliminada"),
                    @ApiResponse(responseCode = "404", description = "Materia no encontrada")
            }
    )
    public ResponseEntity<String> deleteSubject(@PathVariable Long id) {
        if (subjectService.deleteSubject(id)) {
            return ResponseEntity.ok("La materia ha sido eliminada del sistema.");
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/code/{code}")
    @Operation(
            summary = "Buscar materia por código",
            tags = {"Materias"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Materia encontrada"),
                    @ApiResponse(responseCode = "404", description = "No encontrada")
            }
    )
    public ResponseEntity<Subject> getByCode(@PathVariable String code) {
        Optional<Subject> subject = subjectService.findByCode(code);
        return subject.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/career/{careerId}")
    @Operation(
            summary = "Listar materias por carrera",
            tags = {"Materias"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de materias recuperada")
            }
    )
    public ResponseEntity<List<Subject>> getSubjectsByCareer(@PathVariable Long careerId) {
        return ResponseEntity.ok(subjectService.findByCareer(careerId));
    }
}
