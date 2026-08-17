package com.example.gestionemployes.repository;

import com.example.gestionemployes.entity.Employe;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;


@Repository

public class EmployeRepositoryImpl implements EmployeRepository {

    private final List<Employe> employes = new ArrayList<>();
    private final AtomicLong compteurId = new AtomicLong(1);

    @Override
    public Employe sauvegarder(Employe employe) {
        employe.setId(compteurId.getAndIncrement());
        employes.add(employe);
        return employe;
    }

    @Override
    public List<Employe> trouverTous() {

        return employes;
//        return List.of(
//                new Employe(1L, "Nkomo", "Alice", "Dev", 10000),
//                new Employe(2L, "Dongmo", "Russel", "DevOps", 2000000),
//                new Employe(3L, "Abega", "Alice", "Dev", 10000),
//                new Employe(4L, "Nkomo", "Judith", "Dev", 10000),
//                new Employe(5L, "Kenfack", "Louis", "Dev", 10000)
//        );
    }

    @Override
    public Optional<Employe> trouverParId(Long id) {
        return employes.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    @Override
    public boolean supprimer(Long id) {
        return employes.removeIf(e -> e.getId().equals(id));
    }
}