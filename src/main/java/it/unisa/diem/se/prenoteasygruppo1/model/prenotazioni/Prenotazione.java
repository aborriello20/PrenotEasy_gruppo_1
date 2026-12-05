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
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * inv: oraInizio < oraFine
 * Nel file vengono salvati solo il codice dell'aula e l'email
 * del docente (immutabili).
 */
public class Prenotazione implements Scrivibile {

    // associazioni verso Docente, Aula, TipoAttivita (1)
    private Docente docente;
    private Aula aula;
    private TipoAttivita tipoAttivita;

    private String nomeAttivita;
    private LocalDate data;
    private LocalTime oraInizio;
    private LocalTime oraFine;

    // costruttore
    public Prenotazione(Docente docente, Aula aula, TipoAttivita tipoAttivita,
                        String nomeAttivita, LocalDate data,
                        LocalTime oraInizio, LocalTime oraFine) {
        // TODO: verificare l'invariante oraInizio < oraFine
        this.docente = docente;
        this.aula = aula;
        this.tipoAttivita = tipoAttivita;
        this.nomeAttivita = nomeAttivita;
        this.data = data;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
    }

    // metodi getter
    public Docente getDocente() {
        // TODO
        return null;
    }

    public Aula getAula() {
        // TODO
        return null;
    }

    public TipoAttivita getTipoAttivita() {
        // TODO
        return null;
    }

    public String getNomeAttivita() {
        // TODO
        return null;
    }

    public LocalDate getData() {
        // TODO
        return null;
    }

    public LocalTime getOraInizio() {
        // TODO
        return null;
    }

    public LocalTime getOraFine() {
        // TODO
        return null;
    }

    // metodi setter - visibilità di package
    void setDocente(Docente docente) {
        // TODO
    }

    void setAula(Aula aula) {
        // TODO
    }

    void setTipoAttivita(TipoAttivita tipoAttivita) {
        // TODO
    }

    void setNomeAttivita(String nomeAttivita) {
        // TODO
    }

    void setData(LocalDate data) {
        // TODO
    }

    void setOraInizio(LocalTime oraInizio) {
        // TODO: rispettare oraInizio < oraFine
    }

    void setOraFine(LocalTime oraFine) {
        // TODO: rispettare oraInizio < oraFine
    }

    // metodi Scrivibile
    @Override
    public String getIntestazione() {
        // TODO
        return null;
    }

    @Override
    public String toRow() {
        // TODO: salvare solo codice aula ed email docente
        return null;
    }
}
