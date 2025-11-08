package com.restaurant.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int rola;
    private String imie;
    private String nazwisko;
    private String email;
    private String telefon;

    //Konstruktor dla JPA
    public User() {}

    //Konstruktory z polami
    public User(int rola,String imie, String nazwisko, String email, String telefon) {
        this.rola = rola;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.email = email;
        this.telefon = telefon;
    }

    //Gettery i Settery
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getRola() { return rola; }
    public void setRola(int rola) { this.rola = rola; }

    public String getImie() { return imie;}
    public void setImie(String imie) { this.imie = imie; }

    public String getNazwisko() { return nazwisko; }
    public void setNazwisko(String nazwisko) { this.nazwisko = nazwisko; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    //Metody role biznesowe
    public boolean isAdmin() { return rola == 1; }
    public boolean isWaiter() { return rola == 2; }
    public boolean isClient() { return rola == 3; }
}
