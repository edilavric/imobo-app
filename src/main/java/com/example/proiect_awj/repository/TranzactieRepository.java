package com.example.proiect_awj.repository;
import com.example.proiect_awj.model.Tranzactie;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;



import java.util.List;
@Repository

public interface TranzactieRepository extends JpaRepository<Tranzactie, Long> {

    List<Tranzactie> findByCumparatorId(Long idCumparator);

}
