package com.example.demo2.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.demo2.models.Career;
import com.example.demo2.models.dto.CareerRequestDto;
import com.example.demo2.repository.CareerRepository;
import com.example.demo2.services.CareerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/career")
@RestController
@CrossOrigin(origins = {"http://localhost:4200", "https://jdka-suburbio.github.io", "http://localhost:5173"})
@Tag(name="Carreras", description="Controlador para la gestión de carreras universitarias")
public class CareerController {
    @Autowired
    private CareerRepository careerRepository;

    @Autowired
    private CareerService careerService;

    @GetMapping
    @Operation(
            summary = "Obtener todas las carreras",
            tags = {"Carreras"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de carreras recuperada exitosamente")
            }
    )
    public List<Career> getCareers(){
        // Recupera todas las carreras disponibles en la base de datos
        return careerRepository.findAll();
    }

    @PostMapping
    @Operation(
            summary = "Registrar nueva carrera",
            tags = {"Carreras"},
            responses = {
                    @ApiResponse(responseCode = "201", description = "Carrera creada exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Petición inválida")
            }
    )
    public ResponseEntity<String> postCareer(@RequestBody CareerRequestDto career){
        try {
            if (career == null || career.getName() == null || career.getName().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Error: El nombre de la carrera no puede estar vacío.");
            }
            var carreraRegistrada = careerService.createCareerWithRelations(career);
            if(carreraRegistrada == null)
                return ResponseEntity.badRequest().body("Error: Hubo un problema al intentar crear la carrera.");
            return ResponseEntity.status(201).body("Carrera registrada exitosamente. ID: " + carreraRegistrada.getId());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error inesperado: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar una carrera",
            tags = {"Carreras"},
            responses = {
                    @ApiResponse(responseCode = "200", description = "Carrera eliminada correctamente"),
                    @ApiResponse(responseCode = "404", description = "Carrera no encontrada")
            }
    )
    public String deleteCareer(@PathVariable Long id)
    {
        if(!careerRepository.existsById(id))
        {
            return "No se encontró la carrera especificada.";
        }
        careerRepository.deleteById(id);
        return  "La carrera ha sido eliminada correctamente.";
    }
}
