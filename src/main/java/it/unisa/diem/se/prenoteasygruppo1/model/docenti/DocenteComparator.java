/**
 * @file DocenteComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Docente,
 * utilizzati per l'ordinamento dei docenti.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import java.util.Comparator;

/**
 * @brief Classe che implementa l'interfaccia Comparator\<Docente\>
 * 
 * @see Aula
 */
public class DocenteComparator implements Comparator<Docente> {

    /**
     * @brief Confronta due docenti secondo l'ordine anagrafico predefinito.
     *
     * Applica in cascata i criteri: cognome (alfabetico case-insensitive),
     * nome (alfabetico case-insensitive) ed email (alfabetico case-insensitive
     * con spareggio case-sensitive).
     *
     * @param[in] d1 primo docente da confrontare
     * @param[in] d2 secondo docente da confrontare
     *
     * @pre @p d1 != null
     * @pre @p d2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p d1 precede @p d2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     *
     * @see Docente#equals(Object)
     */
    @Override
    public int compare(Docente d1, Docente d2) {
        int cmp = d1.getCognome().compareToIgnoreCase(d2.getCognome());
        if (cmp != 0) {
            return cmp;
        }

        cmp = d1.getNome().compareToIgnoreCase(d2.getNome());
        if (cmp != 0) {
            return cmp;
        }

        cmp = d1.getEmail().compareToIgnoreCase(d2.getEmail());
        if (cmp != 0) {
            return cmp;
        }

        return d1.getEmail().compareTo(d2.getEmail());
    }
}