package com.example.demo2.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "career")
public class Career {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre de la carrera.
     */
    private String name;

    /**
     * Descripción breve de la carrera.
     */
    private String description;

    /**
     * Institución educativa a la que pertenece.
     */
    private String institution;
    //String UrlImage;

    @OneToMany(mappedBy = "career", cascade = CascadeType.ALL)
    private List<Subject> subjects;

    @OneToMany(mappedBy = "career", cascade = CascadeType.ALL)
    private List<Student> students;

    public Career(String description, String institution, String name) {
        this.description = description;
        this.institution = institution;
        this.name = name;
        this.subjects = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public Career(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
    /*
    public String getUrlImage() {
        return UrlImage;
    }

    public void setUrlImage(String urlImage) {
        UrlImage = urlImage;
    }
    */
}
