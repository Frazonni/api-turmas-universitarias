package com.universidade.api.service;

import com.universidade.api.model.Turma;
import com.universidade.api.repository.TurmaRepository;
import com.universidade.api.repository.CursoRepository;
import com.universidade.api.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TurmaService {
    
    @Autowired
    private TurmaRepository turmaRepository;
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private ProfessorRepository professorRepository;
    
    public List<Turma> listarTodos() {
        return turmaRepository.findAll();
    }
    
    public Turma buscarPorId(Long id) {
        return turmaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Turma não encontrada com ID: " + id));
    }
    
    @Transactional
    public Turma criar(Turma turma) {
        if (turmaRepository.findByCodigo(turma.getCodigo()).isPresent()) {
            throw new RuntimeException("Já existe uma turma com este código");
        }
        
        if (!cursoRepository.existsById(turma.getCurso().getId())) {
            throw new RuntimeException("Curso não encontrado");
        }
        
        if (!professorRepository.existsById(turma.getProfessor().getId())) {
            throw new RuntimeException("Professor não encontrado");
        }
        
        return turmaRepository.save(turma);
    }
    
    @Transactional
    public Turma atualizar(Long id, Turma turmaAtualizada) {
        Turma turma = buscarPorId(id);
        
        if (!turma.getCodigo().equals(turmaAtualizada.getCodigo()) &&
            turmaRepository.findByCodigo(turmaAtualizada.getCodigo()).isPresent()) {
            throw new RuntimeException("Já existe uma turma com este código");
        }
        
        if (!cursoRepository.existsById(turmaAtualizada.getCurso().getId())) {
            throw new RuntimeException("Curso não encontrado");
        }
        
        if (!professorRepository.existsById(turmaAtualizada.getProfessor().getId())) {
            throw new RuntimeException("Professor não encontrado");
        }
        
        turma.setCodigo(turmaAtualizada.getCodigo());
        turma.setSemestre(turmaAtualizada.getSemestre());
        turma.setAno(turmaAtualizada.getAno());
        turma.setCurso(turmaAtualizada.getCurso());
        turma.setProfessor(turmaAtualizada.getProfessor());
        
        return turmaRepository.save(turma);
    }
    
    @Transactional
    public void deletar(Long id) {
        Turma turma = buscarPorId(id);
        turmaRepository.delete(turma);
    }
}