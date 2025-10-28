package com.example.CriptoPr.service;

import com.example.CriptoPr.entity.EstudianteWeb;
import com.example.CriptoPr.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository repository;


    public List<EstudianteWeb> listar() {
        return repository.findAll();
    }

    public EstudianteWeb buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public EstudianteWeb registrar(EstudianteWeb e) {
        return repository.save(e);
    }

    public EstudianteWeb actualizar(EstudianteWeb e) {
        return repository.save(e);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    public EstudianteWeb buscarPorDNI(String dni) {
        return repository.findByNdniEstdWeb(dni);
    }
}
