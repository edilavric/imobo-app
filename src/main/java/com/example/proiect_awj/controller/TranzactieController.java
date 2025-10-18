package com.example.proiect_awj.controller;
import com.example.proiect_awj.model.Proprietate;
import com.example.proiect_awj.model.Tranzactie;



import com.example.proiect_awj.service.ServiciuTranzactie;



import org.springframework.beans.factory.annotation.Autowired;



import org.springframework.web.bind.annotation.*;







import java.util.List;

@RestController
@RequestMapping("/tranzactii")

public class TranzactieController {

    @Autowired
    private ServiciuTranzactie serviciuTranzactie;

    // Endpoint pentru efectuarea unei tranzacții
    @PostMapping("/efectuare")
    public Tranzactie efectueazaTranzactie(@RequestParam Long idCumparator, @RequestParam Long idVanzator,
                                           @RequestParam Long idProprietate) {

        return serviciuTranzactie.efectueazaTranzactie(idCumparator, idVanzator, idProprietate);

    }

    // Endpoint pentru obținerea tuturor tranzacțiilor
    @GetMapping("/")
    public List<Tranzactie> getToateTranzactiile() {
        return serviciuTranzactie.getToateTranzactiile();
    }

    // Endpoint pentru proprietatile unui cumparator
    @GetMapping("/cumparator/{id}")
    public List<Proprietate> getProprietatiCumparator(@PathVariable Long id) {
        return serviciuTranzactie.getProprietatiCumparator(id);
    }

}
