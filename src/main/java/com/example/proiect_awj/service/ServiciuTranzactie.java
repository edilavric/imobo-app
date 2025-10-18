package com.example.proiect_awj.service;
import com.example.proiect_awj.model.Tranzactie;



import com.example.proiect_awj.repository.TranzactieRepository;



import com.example.proiect_awj.model.Utilizator;



import com.example.proiect_awj.repository.UtilizatorRepository;



import com.example.proiect_awj.model.Proprietate;



import com.example.proiect_awj.repository.ProprietateRepository;



import org.springframework.beans.factory.annotation.Autowired;



import org.springframework.stereotype.Service;







import java.math.BigDecimal;



import java.util.List;



import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class ServiciuTranzactie {

    @Autowired
    private TranzactieRepository tranzactieRepository;

    @Autowired
    private UtilizatorRepository utilizatorRepository;

    @Autowired
    private ProprietateRepository proprietateRepository;

    // Metoda pentru efectuarea unei tranzactii
    public Tranzactie efectueazaTranzactie(Long idCumparator, Long idVanzator, Long idProprietate) {

        Optional<Utilizator> cumparatorOptional = utilizatorRepository.findById(idCumparator);
        Optional<Utilizator> vanzatorOptional = utilizatorRepository.findById(idVanzator);
        Optional<Proprietate> proprietateOptional = proprietateRepository.findById(idProprietate);

        if (cumparatorOptional.isPresent() && vanzatorOptional.isPresent() && proprietateOptional.isPresent()) {
            Utilizator cumparator = cumparatorOptional.get();
            Utilizator vanzator = vanzatorOptional.get();
            Proprietate proprietate = proprietateOptional.get();

            // Verific daca balanta cumparatorului permite tranzactia

            if (cumparator.getBalanta().compareTo(proprietate.getPret()) >= 0) {
                // Realizez tranzactia

                BigDecimal nouaBalantaCumparator = cumparator.getBalanta().subtract(proprietate.getPret());
                cumparator.setBalanta(nouaBalantaCumparator);
                utilizatorRepository.save(cumparator); // Actualizez balanta cumparatorului
                BigDecimal nouaBalantaVanzator = vanzator.getBalanta().add(proprietate.getPret());
                vanzator.setBalanta(nouaBalantaVanzator);
                utilizatorRepository.save(vanzator); // Actualizez balanta vanzatorului

                // Actualizez statusul proprietatii

                proprietate.setStatus(Proprietate.Status.valueOf("VANDUT"));
                proprietateRepository.save(proprietate);

                // Crezz tranzactia

                Tranzactie tranzactie = new Tranzactie();
                tranzactie.setCumparator(cumparator);
                tranzactie.setVanzator(vanzator);
                tranzactie.setProprietate(proprietate);
                tranzactie.setPret(proprietate.getPret());

                return tranzactieRepository.save(tranzactie); // Salvez tranzactia in bd

            }

        }

        return null; // Daca nu sunt indeplinite conditiile

    }

    // Metoda pentru obținerea tuturor tranzacțiilor
    public List<Tranzactie> getToateTranzactiile() {



        return tranzactieRepository.findAll();



    }

    public List<Proprietate> getProprietatiCumparator(Long cumparatorId) {
        List<Tranzactie> tranzactii = tranzactieRepository.findByCumparatorId(cumparatorId);
        return tranzactii.stream()
                .map(Tranzactie::getProprietate)
                .collect(Collectors.toList());
    }


}
