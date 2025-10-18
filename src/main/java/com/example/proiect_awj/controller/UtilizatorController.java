package com.example.proiect_awj.controller;
import com.example.proiect_awj.model.Utilizator;
import com.example.proiect_awj.repository.UtilizatorRepository;
import com.example.proiect_awj.service.ServiciuUtilizator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/utilizatori")
public class UtilizatorController {
    @Autowired
    private ServiciuUtilizator serviciuUtilizator;

    @PostMapping("/inregistrare")
    public ResponseEntity<?> inregistreazaUtilizator(
            @RequestParam String numeUtilizator,
            @RequestParam String parola,
            @RequestParam String rol,
            @RequestParam BigDecimal balantaInitiala) {
        try {
            Utilizator utilizator = serviciuUtilizator.inregistreazaUtilizator(
                    numeUtilizator,
                    parola,
                    rol,
                    balantaInitiala
            );
            return ResponseEntity.ok(utilizator);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/autentificare")
    public ResponseEntity<?> autentificare(
            @RequestParam String numeUtilizator,
            @RequestParam String parola,
            @RequestParam String rol) {
        try {
            Optional<Utilizator> utilizator = serviciuUtilizator.autentifica(numeUtilizator, parola, rol);
            if (utilizator.isPresent()) {
                return ResponseEntity.ok(utilizator.get());
            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credențiale invalide");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
