package com.example.proiect_awj.controller;
import com.example.proiect_awj.model.Proprietate;


import com.example.proiect_awj.repository.ProprietateRepository;
import com.example.proiect_awj.service.ServiciuProprietate;



import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;







import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/proprietati")
public class ProprietateController {
    @Autowired
    private ServiciuProprietate serviciuProprietate;

    @Autowired
    private ProprietateRepository proprietateRepository;

    // Endpoint pentru crearea unei proprietati
    @PostMapping("/adaugare")
    public Proprietate adaugaProprietate(@RequestBody Proprietate proprietate) {
        return serviciuProprietate.adaugaProprietate(proprietate); 
    }

    // Endpoint pentru obtinerea tuturor proprietatilor
    @GetMapping("/")
    public List<Proprietate> getToateProprietatile() {
        return serviciuProprietate.getToateProprietatile();
    }

    // Endpoint pentru modificarea statusului unei proprietati
    @PutMapping("/{id}/status")
    public Proprietate actualizeazaStatus(@PathVariable Long id, @RequestParam String status) {
        return serviciuProprietate.actualizeazaStatus(id, status);
    }

    //Endpoint pentru proprietatile vanzatorului
    @GetMapping("/vanzator/{id}")
    public List<Proprietate> getProprietatiVanzator(@PathVariable Long id) {
        return serviciuProprietate.getProprietatiByVanzatorId(id);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Proprietate> getProprietateById(@PathVariable Long id) {
        Optional<Proprietate> proprietate = proprietateRepository.findById(id);
        return proprietate.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
