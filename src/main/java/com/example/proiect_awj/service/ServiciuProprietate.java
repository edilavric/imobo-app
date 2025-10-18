package com.example.proiect_awj.service;

import com.example.proiect_awj.exception.ValidationException;
import com.example.proiect_awj.model.Proprietate;
import com.example.proiect_awj.repository.ProprietateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ServiciuProprietate {

    private final ProprietateRepository proprietateRepository;

    @Autowired
    public ServiciuProprietate(ProprietateRepository proprietateRepository) {
        this.proprietateRepository = proprietateRepository;
    }

    public Proprietate adaugaProprietate(Proprietate proprietate) {
        // Validare tip
        if (proprietate.getTip() == null || proprietate.getTip().trim().isEmpty()) {
            throw new ValidationException("Tipul proprietății este obligatoriu!");
        }
        if (proprietate.getTip().length() > 25  ) {
            throw new ValidationException("Tipul proprietății nu poate depăși 25 de caractere!");
        }
        // Validare suprafața
        if (proprietate.getSuprafata() == null) {
            throw new ValidationException("Suprafața este obligatorie!");
        }
        if (proprietate.getSuprafata().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Suprafața trebuie să fie mai mare decât 0!");
        }
        // Validare locatie
        if (proprietate.getLocatie() == null || proprietate.getLocatie().trim().isEmpty()) {
            throw new ValidationException("Locația este obligatorie!");
        }
        if (proprietate.getLocatie().length() > 30) {
            throw new ValidationException("Locația nu poate depăși 30 de caractere!");
        }
        // Validare pret
        if (proprietate.getPret() == null) {
            throw new ValidationException("Prețul este obligatoriu!");
        }
        if (proprietate.getPret().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Prețul trebuie să fie mai mare decât 0!");
        }
        // Validare telefon
        if (proprietate.getTelefon() == null || proprietate.getTelefon().trim().isEmpty()) {
            throw new ValidationException("Numărul de telefon este obligatoriu!");
        }
        if (!proprietate.getTelefon().matches("^[0-9]{10}$")) {
            throw new ValidationException("Numărul de telefon trebuie să conțină exact 10 cifre!");
        }
        // Validare vanzator
        if (proprietate.getVanzator() == null) {
            throw new ValidationException("Vânzătorul este obligatoriu!");
        }
        return proprietateRepository.save(proprietate);
    }

    public List<Proprietate> getToateProprietatile() {
        return proprietateRepository.findAll();
    }

    public Proprietate actualizeazaStatus(Long id, String status) {
        Optional<Proprietate> proprietateOptional = proprietateRepository.findById(id);

        if (proprietateOptional.isEmpty()) {
            throw new ValidationException("Proprietatea nu a fost găsită!");
        }

        try {
            Proprietate proprietate = proprietateOptional.get();
            proprietate.setStatus(Proprietate.Status.valueOf(status));
            return proprietateRepository.save(proprietate);
        } catch (IllegalArgumentException e) {
            throw new ValidationException("Status invalid!");
        }
    }

    public List<Proprietate> getProprietatiByVanzatorId(Long vanzatorId) {
        if (vanzatorId == null) {
            throw new ValidationException("ID-ul vânzătorului este obligatoriu!");
        }
        return proprietateRepository.findByVanzatorId(vanzatorId);
    }
}