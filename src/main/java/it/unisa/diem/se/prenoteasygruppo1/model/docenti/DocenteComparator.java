/**
 * @file DocenteComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Docente,
 * utilizzati per l'ordinamento dei docenti.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;


public final class DocenteComparator {

    /**
     * @brief Costruttore privato per impedire l'istanziazione della classe di utilità.
     */
    private DocenteComparator() {
    }

    /**
     * @brief Confronta due docenti in base al cognome.
     *
     * Il confronto viene effettuato in ordine alfabetico case-insensitive.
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
     */
    public static int perCognome(Docente d1, Docente d2) {
        return d1.getCognome().compareToIgnoreCase(d2.getCognome());
    }

    /**
     * @brief Confronta due docenti in base al nome.
     *
     * Il confronto viene effettuato in ordine alfabetico case-insensitive.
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
     */
    public static int perNome(Docente d1, Docente d2) {
        return d1.getNome().compareToIgnoreCase(d2.getNome());
    }

    /**
     * @brief Confronta due docenti in base all'indirizzo email univoco.
     *
     * Il confronto è alfabetico case-insensitive con spareggio case-sensitive.
     *
     * @param[in] d1 primo docente da confrontare
     * @param[in] d2 secondo docente da confrontare
     *
     * @pre @p d1 != null
     * @pre @p d2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p d1 precede @p d2, @c 0 se hanno la stessa email,
     *         valore positivo altrimenti
     *
     * @see Docente#equals(Object)
     */
    public static int perEmail(Docente d1, Docente d2) {
        int cmp = d1.getEmail().compareToIgnoreCase(d2.getEmail());
        if (cmp != 0) {
            return cmp;
        }
        return d1.getEmail().compareTo(d2.getEmail());
    }

    /**
     * @brief Confronta due docenti secondo l'ordine anagrafico predefinito.
     *
     * Applica in cascata i criteri: cognome, nome ed email.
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
     */
    public static int perOrdinePredefinito(Docente d1, Docente d2) {
        int cmp = perCognome(d1, d2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perNome(d1, d2);
        if (cmp != 0) {
            return cmp;
        }

        return perEmail(d1, d2);
    }
}