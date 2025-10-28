package com.example.CriptoPr.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "estudianteweb")
public class EstudianteWeb {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int codiEstdWeb;

    @Column(length = 50)
    private String ndniEstdWeb;

    @Column(length = 50)
    private String appaEstdWeb;

    @Column(length = 50)
    private String apmaEstdWeb;

    @Column(length = 50)
    private String nombEstdWeb;

    private LocalDate fechNaciEstdWeb;

    @Column(length = 100)
    private String logiEstd;

    @Column(length = 500)
    private String passEstd;

    // Getters y Setters
    public int getCodiEstdWeb() {
        return codiEstdWeb;
    }

    public void setCodiEstdWeb(int codiEstdWeb) {
        this.codiEstdWeb = codiEstdWeb;
    }

    public String getNdniEstdWeb() {
        return ndniEstdWeb;
    }

    public void setNdniEstdWeb(String ndniEstdWeb) {
        this.ndniEstdWeb = ndniEstdWeb;
    }

    public String getAppaEstdWeb() {
        return appaEstdWeb;
    }

    public void setAppaEstdWeb(String appaEstdWeb) {
        this.appaEstdWeb = appaEstdWeb;
    }

    public String getApmaEstdWeb() {
        return apmaEstdWeb;
    }

    public void setApmaEstdWeb(String apmaEstdWeb) {
        this.apmaEstdWeb = apmaEstdWeb;
    }

    public String getNombEstdWeb() {
        return nombEstdWeb;
    }

    public void setNombEstdWeb(String nombEstdWeb) {
        this.nombEstdWeb = nombEstdWeb;
    }

    public LocalDate getFechNaciEstdWeb() {
        return fechNaciEstdWeb;
    }

    public void setFechNaciEstdWeb(LocalDate fechNaciEstdWeb) {
        this.fechNaciEstdWeb = fechNaciEstdWeb;
    }

    public String getLogiEstd() {
        return logiEstd;
    }

    public void setLogiEstd(String logiEstd) {
        this.logiEstd = logiEstd;
    }

    public String getPassEstd() {
        return passEstd;
    }

    public void setPassEstd(String passEstd) {
        this.passEstd = passEstd;
    }
}
