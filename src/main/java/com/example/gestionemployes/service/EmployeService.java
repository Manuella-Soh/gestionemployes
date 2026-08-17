package com.example.gestionemployes.service;

import com.example.gestionemployes.entity.Employe;
import com.example.gestionemployes.repository.EmployeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class EmployeService {
    // "final" : une fois fournie dans le constructeur, cette référence ne changera plus
    private final EmployeRepository employeRepository;

    // Injection par constructeur : Spring fournit automatiquement le Repository ici
    public EmployeService(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    // Toute la vérification métier se fait ICI, avant d'enregistrer
    public Employe ajouterEmploye(Employe employe) {
        if (employe.getNom() == null || employe.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'employé est obligatoire");
        }
        if (employe.getSalaire() < 0) {
            throw new IllegalArgumentException("Le salaire ne peut pas être négatif");
        }
        return employeRepository.sauvegarder(employe);
    }

    public List<Employe> listerEmployes() {
        return employeRepository.trouverTous();
    }

    public Optional<Employe> obtenirEmploye(Long id) {
        return employeRepository.trouverParId(id);
    }

    public Optional<Employe> modifierEmploye(Long id, Employe nouvellesInfos) {
        Optional<Employe> employeExistant = employeRepository.trouverParId(id);

        if (employeExistant.isPresent()) {
            Employe employe = employeExistant.get();
            employe.setNom(nouvellesInfos.getNom());
            employe.setPrenom(nouvellesInfos.getPrenom());
            employe.setPoste(nouvellesInfos.getPoste());
            employe.setSalaire(nouvellesInfos.getSalaire());
            return Optional.of(employe);
        }
        return Optional.empty();
    }

    public boolean supprimerEmploye(Long id) {
        return employeRepository.supprimer(id);
    }

}
