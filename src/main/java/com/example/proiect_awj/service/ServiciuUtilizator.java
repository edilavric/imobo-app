package com.example.proiect_awj.service;
import com.example.proiect_awj.exception.ValidationException;
import com.example.proiect_awj.model.Utilizator;
import com.example.proiect_awj.repository.UtilizatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import java.math.BigDecimal;
import java.util.Optional;

@Service
public class ServiciuUtilizator {
    @Autowired
    private UtilizatorRepository utilizatorRepository;

    public Utilizator inregistreazaUtilizator(String numeUtilizator, String parola, String rol,BigDecimal balantaInitiala) {

        // Validare nume utilizator
        if (numeUtilizator == null || numeUtilizator.trim().isEmpty()) {
            throw new ValidationException("Numele de utilizator este obligatoriu!");
        }
        if (numeUtilizator.length() < 3 || numeUtilizator.length() > 20) {
            throw new ValidationException("Numele de utilizator trebuie să aibă între 3 și 20 de caractere!");
        }
        if (utilizatorRepository.findByNumeUtilizator(numeUtilizator) != null) {
            throw new ValidationException("Acest nume de utilizator există deja!");
        }

        // Validare parola
        if (parola == null || parola.trim().isEmpty()) {
            throw new ValidationException("Parola este obligatorie!");
        }
        if (parola.length() < 6) {
            throw new ValidationException("Parola trebuie să aibă cel puțin 6 caractere!");
        }

        // Validare rol
        try {
            Utilizator.Rol.valueOf(rol.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ValidationException("Rolul specificat nu este valid!");
        }

        // Validare balanta
        if (balantaInitiala == null) {
            throw new ValidationException("Balanța inițială este obligatorie!");
        }
        if (balantaInitiala.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Balanța inițială nu poate fi negativă!");
        }

        Utilizator utilizator = new Utilizator();
        utilizator.setNumeUtilizator(numeUtilizator);
        utilizator.setParola(parola);
        utilizator.setRol(Utilizator.Rol.valueOf(rol.toUpperCase()));
        utilizator.setBalanta(balantaInitiala);

        return utilizatorRepository.save(utilizator);
    }

    public Optional<Utilizator> autentifica(String numeUtilizator, String parola, String rol) {
        // Validari
        if (numeUtilizator == null || numeUtilizator.trim().isEmpty()) {
            throw new ValidationException("Numele de utilizator este obligatoriu!");
        }
        if (parola == null || parola.trim().isEmpty()) {
            throw new ValidationException("Parola este obligatorie!");
        }
        if (rol == null || rol.trim().isEmpty()) {
            throw new ValidationException("Rolul este obligatoriu!");
        }

        Utilizator utilizator = utilizatorRepository.findByNumeUtilizator(numeUtilizator);
        if (utilizator == null) {
            throw new ValidationException("Utilizator inexistent!");
        }

        if (!utilizator.getParola().equals(parola)) {
            throw new ValidationException("Parolă incorectă!");
        }

        if (!utilizator.getRol().toString().equals(rol.toUpperCase())) {
            throw new ValidationException("Rol incorect!");
        }

        return Optional.of(utilizator);
    }
}