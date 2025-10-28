package com.example.CriptoPr.controller;

import com.example.CriptoPr.entity.EstudianteWeb;
import com.example.CriptoPr.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    @GetMapping("/listar")
    public List<EstudianteWeb> listar() {
        return service.listar();
    }

    @GetMapping("/buscar/{id}")
    public EstudianteWeb buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/registrar")
    public EstudianteWeb registrar(@RequestBody EstudianteWeb e) {
        return service.registrar(e);
    }

    @PutMapping("/actualizar")
    public EstudianteWeb actualizar(@RequestBody EstudianteWeb e) {
        return service.actualizar(e);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

    @GetMapping("/buscarPorDNI/{dni}")
    public EstudianteWeb buscarPorDNI(@PathVariable String dni) {
        return service.buscarPorDNI(dni);
    }
}
