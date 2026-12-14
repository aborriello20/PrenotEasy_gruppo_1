/**
 * @file PrenotazioneComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Prenotazione,
 * utilizzati per l'ordinamento delle prenotazioni.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.AulaComparator;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.DocenteComparator;
import java.util.Comparator;

/**
 * @brief Classe che implementa l'interfaccia Comparator\<Prenotazione\>
 * 
 * @see Aula
 */
public class PrenotazioneComparator implements Comparator<Prenotazione> {
    
    private final AulaComparator aulaComparator = new AulaComparator();
    
    private final DocenteComparator docenteComparator = new DocenteComparator();
    
    
    /**
     * @brief Confronta due prenotazioni secondo l'ordine predefinito.
     *
     * Applica in cascata i criteri: data, ora di inizio, tipo di attività,
     * nome dell'attività (alfabetico case-insensitive), aula (tramite
     * AulaComparator) e infine docente (tramite DocenteComparator) come spareggio.
     *
     * @param[in] p1 prima prenotazione da confrontare
     * @param[in] p2 seconda prenotazione da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p p1 precede @p p2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     *
     * @see AulaComparator#compare(Aula, Aula)
     * @see DocenteComparator#compare(Docente, Docente)
     */
    @Override
    public int compare(Prenotazione p1, Prenotazione p2) {
        int cmp = p1.getData().compareTo(p2.getData());
        if (cmp != 0) {
            return cmp;
        }

        cmp = p1.getOraInizio().compareTo(p2.getOraInizio());
        if (cmp != 0) {
            return cmp;
        }

        cmp = p1.getTipoAttivita().compareTo(p2.getTipoAttivita());
        if (cmp != 0) {
            return cmp;
        }

        cmp = p1.getNomeAttivita().compareToIgnoreCase(p2.getNomeAttivita());
        if (cmp != 0) {
            return cmp;
        }

        cmp = aulaComparator.compare(p1.getAula(), p2.getAula());
        if (cmp != 0) {
            return cmp;
        }

        cmp = docenteComparator.compare(p1.getDocente(), p2.getDocente());
        if (cmp != 0) {
            return cmp;
        }

        return docenteComparator.compare(p1.getDocente(), p2.getDocente());
        
    }
}