/**
 * @file PianoComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Piano,
 * utilizzati per l'ordinamento dei piani.
 * 
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import java.util.Comparator;

/**
 * @brief Classe che implementa l'interfaccia Comparator\<Piano\>
 * 
 * @see Piano
 */
public class PianoComparator implements Comparator<Piano>{

    /**
     * @brief Confronta due piani tramite confronto fra interi.
     *
     * @param[in] p1 primo piano da confrontare
     * @param[in] p2 secondo piano da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p p1 precede @p p2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     *
     * @see Piano::equals(Object)
     */
    public int compare(Piano p1, Piano p2) {
        return Integer.compare(p1.getNumero(), p2.getNumero());
    }
}
