package com.example.demo2.services;

import com.example.demo2.models.Student;
import com.example.demo2.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    /**
     * Recupera el listado completo de estudiantes registrados.
     * @return Lista de estudiantes.
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Busca un estudiante específico por su identificador único.
     * @param id ID del estudiante.
     * @return Optional conteniendo el estudiante si existe.
     */
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    /**
     * Registra un nuevo estudiante en la base de datos.
     * @param student Objeto estudiante a guardar.
     * @return El estudiante guardado.
     */
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    /**
     * Actualiza la información de un estudiante existente.
     * @param id ID del estudiante a actualizar.
     * @param student Nuevos datos del estudiante.
     * @return El estudiante actualizado o null si no existe.
     */
    public Student updateStudent(Long id, Student student) {
        if (studentRepository.existsById(id)) {
            student.setId(id);
            return studentRepository.save(student);
        }
        return null;
    }

    /**
     * Elimina un estudiante del sistema.
     * @param id ID del estudiante a eliminar.
     * @return true si se eliminó correctamente, false si no existía.
     */
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Student> findByStudentCode(String studentCode) {
        return studentRepository.findByStudentCode(studentCode);
    }

    public List<Student> findByCareer(Long careerId) {
        return studentRepository.findByCareerIdOrderByLastNameAsc(careerId);
    }

    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
}
