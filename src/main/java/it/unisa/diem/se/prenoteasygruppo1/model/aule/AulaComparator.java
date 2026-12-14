/**
 * @file AulaComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Aula,
 * utilizzati per l'ordinamento delle aule.
 * 
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import java.util.Comparator;

/**
 * @brief Classe che implementa l'interfaccia Comparator\<Aula\>
 * 
 * @see Aula
 */
public class AulaComparator implements Comparator<Aula> {

    
    /**
     * @brief Confronta due aule secondo l'ordine strutturale predefinito.
     *
     * Applica in cascata i criteri: edificio (alfabetico case-insensitive),
     * piano (numerico crescente), nome (alfabetico case-insensitive),
     * capienza (numerico crescente) e codice (alfabetico case-insensitive
     * con spareggio case-sensitive).
     *
     * @param[in] a1 prima aula da confrontare.
     * @param[in] a2 seconda aula da confrontare.
     *
     * @pre @p a1 diverso da @c null
     * @pre @p a2 diverso da @c null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p a1 precede @p a2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     *
     * @see Aula#equals(Object)
     */
    @Override
    public int compare(Aula a1, Aula a2) {
        int cmp = a1.getEdificio().compareToIgnoreCase(a2.getEdificio());
        if (cmp != 0) {
            return cmp;
        }

        cmp = Integer.compare(a1.getPiano(), a2.getPiano());
        if (cmp != 0) {
            return cmp;
        }

        cmp = a1.getNome().compareToIgnoreCase(a2.getNome());
        if (cmp != 0) {
            return cmp;
        }
        
        cmp = Integer.compare(a1.getCapienza(), a2.getCapienza());
        if (cmp != 0) {
            return cmp;
        }

        cmp = a1.getCodice().compareToIgnoreCase(a2.getCodice());
        if (cmp != 0) {
            return cmp;
        }

        return a1.getCodice().compareTo(a2.getCodice());
    }
}