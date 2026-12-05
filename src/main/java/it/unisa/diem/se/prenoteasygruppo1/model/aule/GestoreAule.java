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
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Caricabile;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntPrenotazioniAule;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class GestoreAule implements IntGestoreAule, Caricabile {

    private String nomeFile;

    // composizione 1 --> 0..*
    private final List<Edificio> edifici = new ArrayList<>();

    // associazione verso IntPrenotazioniAule (1)
    private final IntPrenotazioniAule prenotazioni;

    // costruttore
    public GestoreAule(IntPrenotazioniAule prenotazioni, String nomeFile) {
        // TODO
        this.prenotazioni = prenotazioni;
        this.nomeFile = nomeFile;
    }

    // metodi privati
    private boolean inserisci(Aula aula) {
        // TODO: sola logica di inserimento, senza salvare
        //       (usato da addAula e da fromRow)
        return false;
    }

    private boolean salva() {
        // TODO: salva su nomeFile
        return false;
    }

    // metodi RisolutoreAule
    @Override
    public Aula getAuleConCodice(String codice) {
        // TODO
        return null;
    }

    // metodi IntGestoreAule
    @Override
    public List<Aula> getAule() {
        // TODO
        return null;
    }

    @Override
    public List<Aula> getAuleConNome(String nome) {
        // TODO
        return null;
    }

    @Override
    public List<Aula> getAuleConCapienzaMinima(int capienza) {
        // TODO
        return null;
    }

    @Override
    public List<Aula> getAuleIn(String edificio) {
        // TODO
        return null;
    }

    @Override
    public List<Aula> getAuleIn(String edificio, int piano) {
        // TODO
        return null;
    }

    @Override
    public List<Aula> getAuleDisponibili(LocalDate data, LocalTime oraInizio,
                                         LocalTime oraFine) {
        // TODO: getAule() meno prenotazioni.getAuleOccupate(...)
        return null;
    }

    @Override
    public List<Edificio> getEdifici() {
        // TODO
        return null;
    }

    @Override
    public boolean addAula(Aula aula) {
        // TODO: inserisci(...) e poi salva()
        return false;
    }

    @Override
    public boolean modificaAula(Aula aula, String nuovoNome,
                                String nuovoEdificio, int nuovoPiano,
                                int nuovaCapienza) {
        // TODO: se cambiano edificio/piano: remove, set, add nell'albero;
        //       salva(); se il salvataggio fallisce, annullare la modifica
        return false;
    }

    @Override
    public boolean removeAula(Aula aula) {
        // TODO: prima prenotazioni.removePrenotazioni(aula),
        //       poi rimozione dell'aula e salva()
        return false;
    }

    // metodi Caricabile
    @Override
    public boolean fromRow(String row) {
        // TODO: costruisce un'Aula dalla riga e usa inserisci(...)
        return false;
    }
}
