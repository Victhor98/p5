package com.example.demo2.services;

import com.example.demo2.models.Subject;
import com.example.demo2.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    /**
     * Obtiene la lista de todas las materias registradas.
     * @return Lista completa de materias.
     */
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    /**
     * Busca una materia por su ID.
     * @param id Identificador de la materia.
     * @return Optional con la materia si se encuentra.
     */
    public Optional<Subject> getSubjectById(Long id) {
        return subjectRepository.findById(id);
    }

    /**
     * Guarda una nueva materia en el sistema.
     * @param subject Objeto materia a persistir.
     * @return La materia guardada.
     */
    public Subject createSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    /**
     * Modifica los datos de una materia existente.
     * @param id ID de la materia a modificar.
     * @param subject Datos actualizados.
     * @return La materia actualizada o null si no existe.
     */
    public Subject updateSubject(Long id, Subject subject) {
        if (subjectRepository.existsById(id)) {
            subject.setId(id);
            return subjectRepository.save(subject);
        }
        return null;
    }

    /**
     * Elimina una materia por su ID.
     * @param id ID de la materia.
     * @return true si la eliminación fue exitosa.
     */
    public boolean deleteSubject(Long id) {
        if (subjectRepository.existsById(id)) {
            subjectRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Subject> findByCode(String code) {
        return subjectRepository.findByCode(code);
    }

    public List<Subject> findByCareer(Long careerId) {
        return subjectRepository.findByCareerIdOrderByNameAsc(careerId);
    }
}
