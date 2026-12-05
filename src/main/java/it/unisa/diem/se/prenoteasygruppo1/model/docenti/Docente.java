/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

/**
 *
 * @author Antonio
 */
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;
import java.util.Objects;

public class Docente implements Scrivibile {

    private String nome;
    private String cognome;
    private final String email; // readOnly, unique

    // costruttore
    public Docente(String nome, String cognome, String email) {
        // TODO
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
    }

    // metodi getter
    public String getNome() {
        // TODO
        return null;
    }

    public String getCognome() {
        // TODO
        return null;
    }

    public String getEmail() {
        // TODO
        return null;
    }

    // metodi setter (email non modificabile) - visibilità di package
    void setNome(String nome) {
        // TODO
    }

    void setCognome(String cognome) {
        // TODO
    }

    // metodi Scrivibile
    @Override
    public String getIntestazione() {
        // TODO
        return null;
    }

    @Override
    public String toRow() {
        // TODO
        return null;
    }

    // equals/hashCode basati sull'email (se servono)
    @Override
    public boolean equals(Object obj) {
        // TODO
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        // TODO
        return Objects.hash(email);
    }
}
