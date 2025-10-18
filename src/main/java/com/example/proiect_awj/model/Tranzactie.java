package com.example.proiect_awj.model;
import jakarta.persistence.*;



import java.math.BigDecimal;



import java.time.LocalDateTime;

@Entity
@Table(name = "tranzactii")
public class Tranzactie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "id_proprietate", nullable = false)
    private Proprietate proprietate;

    @ManyToOne
    @JoinColumn(name = "id_cumparator", nullable = false)
    private Utilizator cumparator;
    @ManyToOne
    @JoinColumn(name = "id_vanzator", nullable = false)
    private Utilizator vanzator;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal pret;
    @Column(name = "data_tranzactie")
    private LocalDateTime dataTranzactie = LocalDateTime.now();

    // Getteri si setteri


    public void setId(Long id) {
        this.id = id;
    }

    public void setProprietate(Proprietate proprietate) {
        this.proprietate = proprietate;
    }

    public void setCumparator(Utilizator cumparator) {
        this.cumparator = cumparator;
    }

    public void setVanzator(Utilizator vanzator) {
        this.vanzator = vanzator;
    }

    public void setPret(BigDecimal pret) {
        this.pret = pret;
    }

    public void setDataTranzactie(LocalDateTime dataTranzactie) {
        this.dataTranzactie = dataTranzactie;
    }

    public Long getId() {
        return id;
    }

    public Proprietate getProprietate() {
        return proprietate;
    }

    public Utilizator getCumparator() {
        return cumparator;
    }

    public Utilizator getVanzator() {
        return vanzator;
    }

    public BigDecimal getPret() {
        return pret;
    }

    public LocalDateTime getDataTranzactie() {
        return dataTranzactie;
    }
}
