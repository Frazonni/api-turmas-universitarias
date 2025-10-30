package com.universidade.api.service;

import com.universidade.api.model.Curso;
import com.universidade.api.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CursoService {
    
    @Autowired
    private CursoRepository cursoRepository;
    
    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }
    
    public Curso buscarPorId(Long id) {
        return cursoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Curso não encontrado com ID: " + id));
    }
    
    @Transactional
    public Curso criar(Curso curso) {
        if (cursoRepository.findByCodigo(curso.getCodigo()).isPresent()) {
            throw new RuntimeException("Já existe um curso com este código");
        }
        return cursoRepository.save(curso);
    }
    
    @Transactional
    public Curso atualizar(Long id, Curso cursoAtualizado) {
        Curso curso = buscarPorId(id);
        
        if (!curso.getCodigo().equals(cursoAtualizado.getCodigo()) &&
            cursoRepository.findByCodigo(cursoAtualizado.getCodigo()).isPresent()) {
            throw new RuntimeException("Já existe um curso com este código");
        }
        
        curso.setNome(cursoAtualizado.getNome());
        curso.setCodigo(cursoAtualizado.getCodigo());
        curso.setCargaHoraria(cursoAtualizado.getCargaHoraria());
        curso.setDescricao(cursoAtualizado.getDescricao());
        
        return cursoRepository.save(curso);
    }
    
    @Transactional
    public void deletar(Long id) {
        Curso curso = buscarPorId(id);
        cursoRepository.delete(curso);
    }
}