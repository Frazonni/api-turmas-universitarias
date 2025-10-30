package com.universidade.api.controller;

import com.universidade.api.model.Estudante;
import com.universidade.api.service.EstudanteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudantes")
@Tag(name = "Estudantes", description = "API para gerenciamento de estudantes")
public class EstudanteController {
    
    @Autowired
    private EstudanteService estudanteService;
    
    @GetMapping
    @Operation(summary = "Listar todos os estudantes", description = "Retorna uma lista com todos os estudantes cadastrados")
    public ResponseEntity<List<Estudante>> listarTodos() {
        return ResponseEntity.ok(estudanteService.listarTodos());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar estudante por ID", description = "Retorna um estudante específico pelo seu ID")
    public ResponseEntity<Estudante> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(estudanteService.buscarPorId(id));
    }
    
    @PostMapping
    @Operation(summary = "Criar novo estudante", description = "Cria um novo estudante no sistema")
    public ResponseEntity<Estudante> criar(@Valid @RequestBody Estudante estudante) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estudanteService.criar(estudante));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar estudante", description = "Atualiza os dados de um estudante existente")
    public ResponseEntity<Estudante> atualizar(@PathVariable Long id, @Valid @RequestBody Estudante estudante) {
        return ResponseEntity.ok(estudanteService.atualizar(id, estudante));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar estudante", description = "Remove um estudante do sistema")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        estudanteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}