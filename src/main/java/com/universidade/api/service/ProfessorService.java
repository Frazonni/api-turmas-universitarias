package com.universidade.api.service;

import com.universidade.api.model.Professor;
import com.universidade.api.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProfessorService {
    
    @Autowired
    private ProfessorRepository professorRepository;
    
    public List<Professor> listarTodos() {
        return professorRepository.findAll();
    }
    
    public Professor buscarPorId(Long id) {
        return professorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Professor não encontrado com ID: " + id));
    }
    
    @Transactional
    public Professor criar(Professor professor) {
        if (professorRepository.findByEmail(professor.getEmail()).isPresent()) {
            throw new RuntimeException("Já existe um professor com este email");
        }
        return professorRepository.save(professor);
    }
    
    @Transactional
    public Professor atualizar(Long id, Professor professorAtualizado) {
        Professor professor = buscarPorId(id);
        
        if (!professor.getEmail().equals(professorAtualizado.getEmail()) &&
            professorRepository.findByEmail(professorAtualizado.getEmail()).isPresent()) {
            throw new RuntimeException("Já existe um professor com este email");
        }
        
        professor.setNome(professorAtualizado.getNome());
        professor.setEmail(professorAtualizado.getEmail());
        professor.setTelefone(professorAtualizado.getTelefone());
        professor.setEspecialidade(professorAtualizado.getEspecialidade());
        
        return professorRepository.save(professor);
    }
    
    @Transactional
    public void deletar(Long id) {
        Professor professor = buscarPorId(id);
        professorRepository.delete(professor);
    }
}