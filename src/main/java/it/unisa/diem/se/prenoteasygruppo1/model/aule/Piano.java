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

/**
 * Edificio e Piano sono nodi di un albero di cui l'utente gestisce
 * solo le foglie (le aule).
 */
public class Piano implements NodoAlberoAule {

    private final int numero;

    // composizione 1 --> 0..*
    private final List<Aula> aule = new ArrayList<>();

    // costruttore
    public Piano(int numero) {
        // TODO
        this.numero = numero;
    }

    public int getNumero() {
        // TODO
        return 0;
    }

    public List<Aula> getAule() {
        // TODO
        return null;
    }

    boolean addAula(Aula aula) {
        // TODO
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
