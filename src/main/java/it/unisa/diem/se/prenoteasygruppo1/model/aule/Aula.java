/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

/**
 *
 * @author Antonio
 */
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * context Aula inv: capienza > 0
 * Il codice è unico e non modificabile.
 * edificio e piano duplicano l'informazione della struttura ad albero:
 * vanno tenuti coerenti.
 */
public class Aula implements Scrivibile, NodoAlberoAule {

    private final String codice; // readOnly, unique
    private String nome;
    private String edificio;
    private int piano;
    private int capienza;

    // costruttore
    public Aula(String codice, String nome, String edificio,
                int piano, int capienza) {
        // TODO: verificare l'invariante capienza > 0
        this.codice = codice;
        this.nome = nome;
        this.edificio = edificio;
        this.piano = piano;
        this.capienza = capienza;
    }

    // metodi getter
    public String getCodice() {
        // TODO
        return null;
    }

    public String getNome() {
        // TODO
        return null;
    }

    public String getEdificio() {
        // TODO
        return null;
    }

    public int getPiano() {
        // TODO
        return 0;
    }

    public int getCapienza() {
        // TODO
        return 0;
    }

    // metodi setter (codice non modificabile) - visibilità di package
    void setNome(String nome) {
        // TODO
    }

    void setEdificio(String edificio) {
        // TODO
    }

    void setPiano(int piano) {
        // TODO
    }

    void setCapienza(int capienza) {
        // TODO: rispettare capienza > 0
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

    // metodi NodoAlberoAule
    @Override
    public String getEtichetta() {
        // TODO
        return null;
    }

    @Override
    public List<NodoAlberoAule> getFigli() {
        // le aule sono foglie: lista sempre vuota
        return Collections.emptyList();
    }

    // equals/hashCode basati sul codice
    @Override
    public boolean equals(Object obj) {
        // TODO
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        // TODO
        return Objects.hash(codice);
    }
}
