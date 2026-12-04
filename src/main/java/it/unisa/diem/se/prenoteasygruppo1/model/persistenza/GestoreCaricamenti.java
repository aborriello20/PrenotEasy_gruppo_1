/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;

/**
 *
 * @author Antonio
 */
public class GestoreCaricamenti {

    /**
     * Se il file non esiste o è vuoto ritorna true.
     * Altrimenti salta la prima riga (intestazione) e chiama fromRow
     * per ogni riga, continuando anche dopo un errore.
     * Ritorna false se almeno una riga è stata scartata o il file
     * non è leggibile: in tal caso il programma deve bloccarsi, per
     * non sovrascrivere il file con dati incompleti alla prima modifica.
     * Ordine di caricamento: docenti, aule, prenotazioni.
     */
    public static boolean carica(String nomeFile, Caricabile destinazione) {
        // TODO
        return false;
    }
}
