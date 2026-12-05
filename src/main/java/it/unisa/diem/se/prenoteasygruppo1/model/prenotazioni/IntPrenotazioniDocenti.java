/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

/**
 *
 * @author Antonio
 */
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.util.List;

public interface IntPrenotazioniDocenti {
    List<Prenotazione> getPrenotazioniConDocente(Docente docente);
    boolean removePrenotazioni(Docente docente);
}
