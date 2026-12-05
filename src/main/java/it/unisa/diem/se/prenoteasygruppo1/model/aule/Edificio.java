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
import java.util.ArrayList;
import java.util.List;

public class Edificio implements NodoAlberoAule {

    private final String nome;

    // composizione 1 --> 0..*
    private final List<Piano> piani = new ArrayList<>();

    // costruttore
    public Edificio(String nome) {
        // TODO
        this.nome = nome;
    }

    public String getNome() {
        // TODO
        return null;
    }

    public List<Piano> getPiani() {
        // TODO
        return null;
    }

    /** @return il piano con il numero dato, oppure null se non esiste */
    public Piano getPiano(int numero) {
        // TODO
        return null;
    }

    public List<Aula> getAule() {
        // TODO
        return null;
    }

    boolean addAula(Aula aula) {
        // TODO: trovare/creare il Piano corretto e delegare
        return false;
    }

    boolean removeAula(Aula aula) {
        // TODO
        return false;
    }

    // metodi NodoAlberoAule
    @Override
    public String getEtichetta() {
        // TODO
        return null;
    }

    @Override
    public List<NodoAlberoAule> getFigli() {
        // TODO
        return null;
    }
}
