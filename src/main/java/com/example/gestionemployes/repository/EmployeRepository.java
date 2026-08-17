package com.example.gestionemployes.repository;

import com.example.gestionemployes.entity.Employe;

import java.util.List;
import java.util.Optional;

public interface EmployeRepository {
    Employe sauvegarder(Employe employe);

    List<Employe> trouverTous();

    Optional<Employe> trouverParId(Long id);

    boolean supprimer(Long id);
}
