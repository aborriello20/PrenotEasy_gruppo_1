/**
 * @file EdificioComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Edificio,
 * utilizzati per l'ordinamento degli edifici.
 * 
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import java.util.Comparator;

/**
 * @brief Classe che implementa l'interfaccia `Comparator<Edificio>`
 * 
 * @see Edificio
 * @see Piano
 */
public class EdificioComparator implements Comparator<Edificio>{

    /**
     * @brief Confronta due Edifici tramite confronto fra stringhe.
     *
     * @param[in] e1 primo edificio da confrontare
     * @param[in] e2 secondo edificio da confrontare
     *
     * @pre @p e1 diverso da @c null.
     * @pre @p e2 diverso da @c null.
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p e1 precede @p e2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     *
     * @see Edificio::equals(Object)
     */
    @Override
    public int compare(Edificio e1, Edificio e2) {
        return e1.getNome().compareTo(e2.getNome());
    }
}
