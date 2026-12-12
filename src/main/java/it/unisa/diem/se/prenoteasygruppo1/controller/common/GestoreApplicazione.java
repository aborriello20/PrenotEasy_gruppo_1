/**
 * @file GestoreApplicazione.java
 * @brief Questo file definisce il gestore centrale dei servizi applicativi.
 *
 * @details La classe @c GestoreApplicazione aggrega i riferimenti ai gestori
 * di dominio per aule, docenti e prenotazioni, fornendo ai controller un punto
 * di accesso unico ai dati e alle operazioni del modello.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.common;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.GestoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.IntGestoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.GestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.IntGestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.GestorePrenotazioni;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntGestorePrenotazioni;

/**
 * @class GestoreApplicazione
 * @brief Contenitore centrale dei gestori dei sottosistemi applicativi.
 *
 * @details Incapsula e mette a disposizione dei controller i riferimenti alle
 * interfacce di gestione di aule (@c IntGestoreAule), docenti
 * (@c IntGestoreDocenti) e prenotazioni (@c IntGestorePrenotazioni).
 *
 * @see IntGestoreAule
 * @see IntGestoreDocenti
 * @see IntGestorePrenotazioni
 * @see IntControllerPrincipale
 */
public class GestoreApplicazione {
    private IntGestoreAule gestoreAule;
    private IntGestoreDocenti gestoreDocenti;
    private IntGestorePrenotazioni gestorePrenotazioni;
    
    /**
     * @brief Costruisce un'istanza di @c GestoreApplicazione con i gestori specificati.
     *
     * @details Inizializza gli attributi interni associando le istanze concrete
     * dei gestori delle prenotazioni, dei docenti e delle aule alle rispettive
     * interfacce.
     *
     * @param[in] gestorePrenotazioni Istanza di @c GestorePrenotazioni da associare.
     * @param[in] gestoreDocenti Istanza di @c GestoreDocenti da associare.
     * @param[in] gestoreAule Istanza di @c GestoreAule da associare.
     *
     * @post Gli attributi @c gestorePrenotazioni, @c gestoreDocenti e
     *       @c gestoreAule referenziano le istanze passate come parametro.
     *
     * @see GestorePrenotazioni
     * @see GestoreDocenti
     * @see GestoreAule
     */
    public GestoreApplicazione(GestorePrenotazioni gestorePrenotazioni, GestoreDocenti gestoreDocenti, GestoreAule gestoreAule){
        this.gestorePrenotazioni=gestorePrenotazioni;
        this.gestoreDocenti=gestoreDocenti;
        this.gestoreAule=gestoreAule;
    }
    
    /**
     * @brief Restituisce il gestore delle aule.
     *
     * @return Il riferimento all'istanza di @c IntGestoreAule associata,
     *         oppure @c null se non impostata.
     *
     * @post Lo stato interno del gestore applicativo non viene modificato.
     *
     * @see IntGestoreAule
     */
    public IntGestoreAule getGestoreAule(){
        return gestoreAule;
    }
    
    /**
     * @brief Restituisce il gestore dei docenti.
     *
     * @return Il riferimento all'istanza di @c IntGestoreDocenti associata,
     *         oppure @c null se non impostata.
     *
     * @post Lo stato interno del gestore applicativo non viene modificato.
     *
     * @see IntGestoreDocenti
     */
    public IntGestoreDocenti getGestoreDocenti(){
        return gestoreDocenti;
    }
    
    /**
     * @brief Restituisce il gestore delle prenotazioni.
     *
     * @return Il riferimento all'istanza di @c IntGestorePrenotazioni associata,
     *         oppure @c null se non impostata.
     *
     * @post Lo stato interno del gestore applicativo non viene modificato.
     *
     * @see IntGestorePrenotazioni
     */
    public IntGestorePrenotazioni getGestorePrenotazioni(){
        return gestorePrenotazioni;
    }
}