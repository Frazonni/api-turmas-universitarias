package com.universidade.api.controller;

import com.universidade.api.model.Professor;
import com.universidade.api.service.ProfessorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/professores")
@Tag(name = "Professores", description = "API para gerenciamento de professores")
public class ProfessorController {
    
    @Autowired
    private ProfessorService professorService;
    
    @GetMapping
    @Operation(summary = "Listar todos os professores", description = "Retorna uma lista com todos os professores cadastrados")
    public ResponseEntity<List<Professor>> listarTodos() {
        return ResponseEntity.ok(professorService.listarTodos());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar professor por ID", description = "Retorna um professor específico pelo seu ID")
    public ResponseEntity<Professor> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(professorService.buscarPorId(id));
    }
    
    @PostMapping
    @Operation(summary = "Criar novo professor", description = "Cria um novo professor no sistema")
    public ResponseEntity<Professor> criar(@Valid @RequestBody Professor professor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(professorService.criar(professor));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar professor", description = "Atualiza os dados de um professor existente")
    public ResponseEntity<Professor> atualizar(@PathVariable Long id, @Valid @RequestBody Professor professor) {
        return ResponseEntity.ok(professorService.atualizar(id, professor));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar professor", description = "Remove um professor do sistema")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        professorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}