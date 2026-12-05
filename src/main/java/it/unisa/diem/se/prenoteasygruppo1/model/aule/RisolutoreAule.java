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
public interface RisolutoreAule {
    /** @return l'aula con il codice dato, oppure null se non esiste */
    Aula getAuleConCodice(String codice);
}
