package com.example.CriptoPr.repository;

import com.example.CriptoPr.entity.EstudianteWeb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteRepository extends JpaRepository<EstudianteWeb, Integer> {
    EstudianteWeb findByLogiEstd(String logiEstd);
    EstudianteWeb findByNdniEstdWeb(String ndniEstdWeb);
}