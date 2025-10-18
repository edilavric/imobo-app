package com.example.proiect_awj.model;
import jakarta.persistence.*;



import java.math.BigDecimal;
@Entity
@Table(name = "proprietati")
public class Proprietate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 50)
    private String tip;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal suprafata;
    @Column(nullable = false, length = 100)
    private String locatie;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal pret;
    @Column(length = 12)
    private String telefon;
    @ManyToOne
    @JoinColumn(name = "id_vanzator", nullable = false)
    private Utilizator vanzator;
    @Enumerated(EnumType.STRING)
    private Status status = Status.DISPONIBIL;
    public enum Status {
        DISPONIBIL,
        VANDUT
    }

    // Getteri si setteri


    public void setId(Long id) {
        this.id = id;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public void setSuprafata(BigDecimal suprafata) {
        this.suprafata = suprafata;
    }

    public void setLocatie(String locatie) {
        this.locatie = locatie;
    }

    public void setPret(BigDecimal pret) {
        this.pret = pret;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public void setVanzator(Utilizator vanzator) {
        this.vanzator = vanzator;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getTip() {
        return tip;
    }

    public BigDecimal getSuprafata() {
        return suprafata;
    }

    public String getLocatie() {
        return locatie;
    }

    public BigDecimal getPret() {
        return pret;
    }

    public String getTelefon() {
        return telefon;
    }

    public Utilizator getVanzator() {
        return vanzator;
    }

    public Status getStatus() {
        return status;
    }
}
