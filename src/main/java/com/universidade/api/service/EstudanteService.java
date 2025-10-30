package com.universidade.api.service;

import com.universidade.api.model.Estudante;
import com.universidade.api.repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EstudanteService {
    
    @Autowired
    private EstudanteRepository estudanteRepository;
    
    public List<Estudante> listarTodos() {
        return estudanteRepository.findAll();
    }
    
    public Estudante buscarPorId(Long id) {
        return estudanteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Estudante não encontrado com ID: " + id));
    }
    
    @Transactional
    public Estudante criar(Estudante estudante) {
        if (estudanteRepository.findByMatricula(estudante.getMatricula()).isPresent()) {
            throw new RuntimeException("Já existe um estudante com esta matrícula");
        }
        if (estudanteRepository.findByEmail(estudante.getEmail()).isPresent()) {
            throw new RuntimeException("Já existe um estudante com este email");
        }
        return estudanteRepository.save(estudante);
    }
    
    @Transactional
    public Estudante atualizar(Long id, Estudante estudanteAtualizado) {
        Estudante estudante = buscarPorId(id);
        
        if (!estudante.getMatricula().equals(estudanteAtualizado.getMatricula()) &&
            estudanteRepository.findByMatricula(estudanteAtualizado.getMatricula()).isPresent()) {
            throw new RuntimeException("Já existe um estudante com esta matrícula");
        }
        
        if (!estudante.getEmail().equals(estudanteAtualizado.getEmail()) &&
            estudanteRepository.findByEmail(estudanteAtualizado.getEmail()).isPresent()) {
            throw new RuntimeException("Já existe um estudante com este email");
        }
        
        estudante.setNome(estudanteAtualizado.getNome());
        estudante.setEmail(estudanteAtualizado.getEmail());
        estudante.setMatricula(estudanteAtualizado.getMatricula());
        estudante.setTelefone(estudanteAtualizado.getTelefone());
        
        return estudanteRepository.save(estudante);
    }
    
    @Transactional
    public void deletar(Long id) {
        Estudante estudante = buscarPorId(id);
        estudanteRepository.delete(estudante);
    }
}