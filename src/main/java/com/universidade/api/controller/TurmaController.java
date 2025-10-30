package com.universidade.api.controller;

import com.universidade.api.model.Turma;
import com.universidade.api.service.TurmaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turmas")
@Tag(name = "Turmas", description = "API para gerenciamento de turmas")
public class TurmaController {
    
    @Autowired
    private TurmaService turmaService;
    
    @GetMapping
    @Operation(summary = "Listar todas as turmas", description = "Retorna uma lista com todas as turmas cadastradas")
    public ResponseEntity<List<Turma>> listarTodos() {
        return ResponseEntity.ok(turmaService.listarTodos());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar turma por ID", description = "Retorna uma turma específica pelo seu ID")
    public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(turmaService.buscarPorId(id));
    }
    
    @PostMapping
    @Operation(summary = "Criar nova turma", description = "Cria uma nova turma no sistema")
    public ResponseEntity<Turma> criar(@Valid @RequestBody Turma turma) {
        return ResponseEntity.status(HttpStatus.CREATED).body(turmaService.criar(turma));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar turma", description = "Atualiza os dados de uma turma existente")
    public ResponseEntity<Turma> atualizar(@PathVariable Long id, @Valid @RequestBody Turma turma) {
        return ResponseEntity.ok(turmaService.atualizar(id, turma));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar turma", description = "Remove uma turma do sistema")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        turmaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}