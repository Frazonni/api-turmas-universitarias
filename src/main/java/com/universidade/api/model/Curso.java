package com.universidade.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cursos")
public class Curso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome do curso é obrigatório")
    @Column(nullable = false)
    private String nome;
    
    @NotBlank(message = "Código do curso é obrigatório")
    @Column(nullable = false, unique = true)
    private String codigo;
    
    @NotNull(message = "Carga horária é obrigatória")
    @Column(nullable = false)
    private Integer cargaHoraria;
    
    @Column(length = 500)
    private String descricao;
    
    @OneToMany(mappedBy = "curso")
    @JsonIgnore
    private List<Turma> turmas = new ArrayList<>();

    // Construtores
    public Curso() {}

    public Curso(String nome, String codigo, Integer cargaHoraria, String descricao) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
        this.descricao = descricao;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Integer getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(Integer cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Turma> getTurmas() {
        return turmas;
    }

    public void setTurmas(List<Turma> turmas) {
        this.turmas = turmas;
    }
}