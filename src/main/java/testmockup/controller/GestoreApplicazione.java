/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmockup.controller;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.GestoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.IntGestoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.GestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.IntGestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.GestorePrenotazioni;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntGestorePrenotazioni;

/**
 *
 * @author Renyl
 */
public class GestoreApplicazione {
    private IntGestoreAule gestoreAule;
    private IntGestoreDocenti gestoreDocenti;
    private IntGestorePrenotazioni gestorePrenotazioni;
    
    
    public GestoreApplicazione(GestorePrenotazioni gestorePrenotazioni, GestoreDocenti gestoreDocenti, GestoreAule gestoreAule){
        this.gestorePrenotazioni=gestorePrenotazioni;
        this.gestoreDocenti=gestoreDocenti;
        this.gestoreAule=gestoreAule;
    }
    
    public IntGestoreAule getGestoreAule(){
        return gestoreAule;
    }
    
    public IntGestoreDocenti getGestoreDocenti(){
        return gestoreDocenti;
    }
    
    public IntGestorePrenotazioni getGestorePrenotazioni(){
        return gestorePrenotazioni;
    }
}
