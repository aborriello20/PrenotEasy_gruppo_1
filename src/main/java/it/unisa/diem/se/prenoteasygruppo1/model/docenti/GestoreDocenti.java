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
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Caricabile;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntPrenotazioniDocenti;
import java.util.ArrayList;
import java.util.List;

public class GestoreDocenti implements IntGestoreDocenti, Caricabile {

    private String nomeFile;

    // composizione 1 --> 0..*
    private final List<Docente> docenti = new ArrayList<>();

    // associazione verso IntPrenotazioniDocenti (1)
    private final IntPrenotazioniDocenti prenotazioni;

    // costruttore
    public GestoreDocenti(IntPrenotazioniDocenti prenotazioni, String nomeFile) {
        // TODO
        this.prenotazioni = prenotazioni;
        this.nomeFile = nomeFile;
    }

    // metodi privati
    private boolean inserisci(Docente docente) {
        // TODO: non salva (usato da addDocente e fromRow)
        return false;
    }

    private boolean salva() {
        // TODO
        return false;
    }

    // metodi RisolutoreDocenti
    @Override
    public Docente getDocentiConEmail(String email) {
        // TODO
        return null;
    }

    // metodi IntGestoreDocenti
    @Override
    public boolean addDocente(Docente docente) {
        // TODO: controllo duplicati con getDocentiConEmail(email) != null,
        //       poi inserisci(...) e salva()
        return false;
    }

    @Override
    public boolean modificaDocente(Docente docenteVecchio, String nuovoNome, String nuovoCognome) {
        // TODO: modifica e salva()
        return false;
    }

    @Override
    public boolean removeDocente(Docente docente) {
        // TODO: prima prenotazioni.removePrenotazioni(docente),
        //       poi rimozione del docente e salva()
        return false;
    }

    @Override
    public List<Docente> getDocentiConNome(String nome) {
        // TODO
        return null;
    }

    @Override
    public List<Docente> getDocentiConCognome(String cognome) {
        // TODO
        return null;
    }

    @Override
    public List<Docente> getDocenti() {
        // TODO
        return null;
    }

    // metodi Caricabile
    @Override
    public boolean fromRow(String row) {
        // TODO: costruisce un Docente dalla riga e usa inserisci(...)
        return false;
    }
}
