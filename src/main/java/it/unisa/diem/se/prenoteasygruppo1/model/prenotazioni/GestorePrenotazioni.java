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
import it.unisa.diem.se.prenoteasygruppo1.model.aule.RisolutoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.RisolutoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Caricabile;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Una prenotazione viene accettata solo se docente e aula sono liberi
 * nella fascia oraria.
 * Ogni metodo che modifica la collezione la salva su nomeFile prima di
 * ritornare.
 * inserisci() non salva: è usato da addPrenotazione (che poi salva) e
 * da fromRow.
 * fromRow risolve aula e docente con i risolutori (se non li trova
 * ritorna false) e controlla i conflitti.
 * setRisolutori va chiamato prima del caricamento.
 */ 
public class GestorePrenotazioni implements IntGestorePrenotazioni,IntPrenotazioniAule, IntPrenotazioniDocenti, Caricabile {

    private String nomeFile;

    // composizione 1 --> 0..*
    private final List<Prenotazione> prenotazioni = new ArrayList<>();

    // associazioni verso i risolutori (1), impostate con setRisolutori
    private RisolutoreAule risolutoreAule;
    private RisolutoreDocenti risolutoreDocenti;

    // costruttore
    public GestorePrenotazioni(String nomeFile) {
        // TODO
        this.nomeFile = nomeFile;
    }

    public void setRisolutori(RisolutoreAule aule, RisolutoreDocenti docenti) {
        // TODO
        this.risolutoreAule = aule;
        this.risolutoreDocenti = docenti;
    }

    // metodi privati
    private boolean docenteLiberoIn(Docente docente, LocalDate data,
                                    LocalTime oraInizio, LocalTime oraFine) {
        // TODO
        return false;
    }

    private boolean aulaLiberaIn(Aula aula, LocalDate data,
                                 LocalTime oraInizio, LocalTime oraFine) {
        // TODO
        return false;
    }

    private boolean inserisci(Prenotazione prenotazione) {
        // TODO: non salva (usato da addPrenotazione e da fromRow)
        return false;
    }

    private boolean salva() {
        // TODO: salva su nomeFile (es. con GestoreSalvataggi)
        return false;
    }

    // metodi IntGestorePrenotazioni
    @Override
    public boolean addPrenotazione(Prenotazione prenotazione) {
        // TODO: controllo conflitti, inserisci(...) e salva()
        return false;
    }

    @Override
    public boolean addPrenotazione(Prenotazione prenotazione,
                                   LocalDate dataDiFine) {
        // TODO: costruire tutte le occorrenze, verificare i conflitti di
        //       ciascuna, inserirle solo se tutte libere, salva() una volta
        return false;
    }

    @Override
    public boolean modificaPrenotazione(Prenotazione prenotazione,
                                        Docente nuovoDocente, Aula nuovaAula,
                                        TipoAttivita nuovoTipoAttivita,
                                        String nuovoNomeAttivita,
                                        LocalDate nuovaData,
                                        LocalTime nuovaOraInizio,
                                        LocalTime nuovaOraFine) {
        // TODO: controllo conflitti escludendo la prenotazione stessa, salva()
        return false;
    }

    @Override
    public boolean removePrenotazione(Prenotazione prenotazione) {
        // TODO
        return false;
    }

    @Override
    public boolean removePrenotazioni(Docente docente) {
        // TODO
        return false;
    }

    @Override
    public boolean removePrenotazioni(Aula aula) {
        // TODO
        return false;
    }

    @Override
    public boolean searchPrenotazione(Prenotazione prenotazione) {
        // TODO
        return false;
    }

    @Override
    public List<Prenotazione> searchPrenotazione(LocalDate data,
                                                 LocalTime oraInizio,
                                                 LocalTime oraFine) {
        // TODO
        return null;
    }

    @Override
    public List<Prenotazione> getPrenotazioni() {
        // TODO
        return null;
    }

    // metodi IntPrenotazioniAule
    @Override
    public List<Aula> getAuleOccupate(LocalDate data, LocalTime oraInizio,
                                      LocalTime oraFine) {
        // TODO
        return null;
    }

    // metodi IntPrenotazioniDocenti
    @Override
    public List<Prenotazione> getPrenotazioniConDocente(Docente docente) {
        // TODO
        return null;
    }

    @Override
    public boolean isRicorrente(Prenotazione p) {
        // TODO
        return false;
    }

    @Override
    public LocalTime inizioRicorrenza(Prenotazione p) {
        // TODO
        return null;
    }

    @Override
    public LocalTime fineRicorrenza(Prenotazione p) {
        // TODO
        return null;
    }

    // metodi Caricabile
    @Override
    public boolean fromRow(String row) {
        // TODO: risolvere aula e docente con i risolutori (altrimenti false),
        //       controllare i conflitti, poi inserisci(...)
        return false;
    }
}