package com.example.proiect_awj.repository;

import com.example.proiect_awj.model.Utilizator;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;
@Repository

public interface UtilizatorRepository extends JpaRepository<Utilizator, Long> {
    Utilizator findByNumeUtilizator(String numeUtilizator);
}
