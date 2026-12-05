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
public interface RisolutoreDocenti {
    /** @return il docente con l'email data, oppure null se non esiste */
    Docente getDocentiConEmail(String email);
}