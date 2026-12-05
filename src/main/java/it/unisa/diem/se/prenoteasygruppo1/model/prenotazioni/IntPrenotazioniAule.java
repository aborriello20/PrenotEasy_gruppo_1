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
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface IntPrenotazioniAule {
    List<Aula> getAuleOccupate(LocalDate data, LocalTime oraInizio,LocalTime oraFine);
    boolean removePrenotazioni(Aula aula);
}