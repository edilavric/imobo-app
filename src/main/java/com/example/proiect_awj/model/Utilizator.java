package com.example.proiect_awj.model;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "utilizatori")
public class Utilizator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nume_utilizator", nullable = false, unique = true, length = 20)
    private String numeUtilizator;
    @Column(nullable = false)
    private String parola;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal balanta;
    public enum Rol {
        CUMPARATOR,
        VANZATOR
    }
    // Getteri si setteri


    public void setId(Long id) {
        this.id = id;
    }

    public void setNumeUtilizator(String numeUtilizator) {
        this.numeUtilizator = numeUtilizator;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public void setBalanta(BigDecimal balanta) {
        this.balanta = balanta;
    }

    public Long getId() {
        return id;
    }

    public String getNumeUtilizator() {
        return numeUtilizator;
    }

    public String getParola() {
        return parola;
    }

    public Rol getRol() {
        return rol;
    }

    public BigDecimal getBalanta() {
        return balanta;
    }
}
