package com.universidade.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "turmas")
public class Turma {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Código da turma é obrigatório")
    @Column(nullable = false, unique = true)
    private String codigo;
    
    @NotBlank(message = "Semestre é obrigatório")
    @Column(nullable = false)
    private String semestre;
    
    @NotNull(message = "Ano é obrigatório")
    @Column(nullable = false)
    private Integer ano;
    
    @ManyToOne
    @JoinColumn(name = "curso_id", nullable = false)
    @NotNull(message = "Curso é obrigatório")
    @JsonIgnoreProperties("turmas")
    private Curso curso;
    
    @ManyToOne
    @JoinColumn(name = "professor_id", nullable = false)
    @NotNull(message = "Professor é obrigatório")
    @JsonIgnoreProperties("turmas")
    private Professor professor;
    
    @ManyToMany
    @JoinTable(
        name = "turma_estudante",
        joinColumns = @JoinColumn(name = "turma_id"),
        inverseJoinColumns = @JoinColumn(name = "estudante_id")
    )
    @JsonIgnoreProperties("turmas")
    private Set<Estudante> estudantes = new HashSet<>();

    // Construtores
    public Turma() {}

    public Turma(String codigo, String semestre, Integer ano, Curso curso, Professor professor) {
        this.codigo = codigo;
        this.semestre = semestre;
        this.ano = ano;
        this.curso = curso;
        this.professor = professor;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Set<Estudante> getEstudantes() {
        return estudantes;
    }

    public void setEstudantes(Set<Estudante> estudantes) {
        this.estudantes = estudantes;
    }
}