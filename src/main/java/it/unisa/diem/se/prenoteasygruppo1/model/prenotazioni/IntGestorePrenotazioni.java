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
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface IntGestorePrenotazioni {

    // adder
    boolean addPrenotazione(Prenotazione prenotazione);

    /**
     * Crea prenotazioni ripetute dalla data della prenotazione fino a
     * dataDiFine. Non usa l'addPrenotazione singola: costruisce tutte le
     * occorrenze, verifica i conflitti di ciascuna e le inserisce solo se
     * sono tutte libere (tutto o niente), poi salva una volta sola.
     */
    boolean addPrenotazione(Prenotazione prenotazione, LocalDate dataDiFine);

    /** Il controllo dei conflitti esclude la prenotazione stessa. */
    boolean modificaPrenotazione(Prenotazione prenotazione, Docente nuovoDocente,Aula nuovaAula, TipoAttivita nuovoTipoAttivita,String nuovoNomeAttivita, LocalDate nuovaData,LocalTime nuovaOraInizio, LocalTime nuovaOraFine);

    // remover
    boolean removePrenotazione(Prenotazione prenotazione);
    boolean removePrenotazioni(Docente docente);
    boolean removePrenotazioni(Aula aula);

    // ricerca (funzionano di fatto come dei getter)
    boolean searchPrenotazione(Prenotazione prenotazione);
    List<Prenotazione> searchPrenotazione(LocalDate data, LocalTime oraInizio,LocalTime oraFine);

    // getter
    List<Prenotazione> getPrenotazioni();

    boolean isRicorrente(Prenotazione p);
    LocalTime inizioRicorrenza(Prenotazione p);
    LocalTime fineRicorrenza(Prenotazione p);
}
