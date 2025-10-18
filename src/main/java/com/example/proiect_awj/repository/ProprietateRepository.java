package com.example.proiect_awj.repository;
import com.example.proiect_awj.model.Proprietate;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
@Repository

public interface ProprietateRepository extends JpaRepository<Proprietate, Long> {

    // Interogare dupa locatie
    Proprietate findByLocatie(String locatie);

    List<Proprietate> findByVanzatorId(Long vanzatorId);
}
