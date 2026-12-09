/**
 * @file AulaComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Aula,
 * utilizzati l'ordinamento delle aule.
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;


public final class AulaComparator {

    /**
     * @brief Costruttore privato per impedire l'istanziazione della classe di utilità.
     */
    private AulaComparator() {
    }

    /**
     * @brief Confronta due aule in base al nome dell'edificio.
     *
     * Il confronto viene effettuato in ordine alfabetico case-insensitive.
     *
     * @param[in] a1 prima aula da confrontare
     * @param[in] a2 seconda aula da confrontare
     *
     * @pre @p a1 != null
     * @pre @p a2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p a1 precede @p a2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     */
    public static int perEdificio(Aula a1, Aula a2) {
        return a1.getEdificio().compareToIgnoreCase(a2.getEdificio());
    }

    /**
     * @brief Confronta due aule in base al numero di piano.
     *
     * Il confronto viene effettuato in ordine numerico crescente.
     *
     * @param[in] a1 prima aula da confrontare
     * @param[in] a2 seconda aula da confrontare
     *
     * @pre @p a1 != null
     * @pre @p a2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p a1 precede @p a2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     */
    public static int perPiano(Aula a1, Aula a2) {
        return Integer.compare(a1.getPiano(), a2.getPiano());
    }

    /**
     * @brief Confronta due aule in base al nome.
     *
     * Il confronto viene effettuato in ordine alfabetico case-insensitive.
     *
     * @param[in] a1 prima aula da confrontare
     * @param[in] a2 seconda aula da confrontare
     *
     * @pre @p a1 != null
     * @pre @p a2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p a1 precede @p a2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     */
    public static int perNome(Aula a1, Aula a2) {
        return a1.getNome().compareToIgnoreCase(a2.getNome());
    }

    /**
     * @brief Confronta due aule in base alla capienza.
     *
     * Il confronto viene effettuato in ordine numerico crescente.
     *
     * @param[in] a1 prima aula da confrontare
     * @param[in] a2 seconda aula da confrontare
     *
     * @pre @p a1 != null
     * @pre @p a2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p a1 precede @p a2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     */
    public static int perCapienza(Aula a1, Aula a2) {
        return Integer.compare(a1.getCapienza(), a2.getCapienza());
    }

    /**
     * @brief Confronta due aule in base al codice univoco.
     *
     * Il confronto è alfabetico case-insensitive con spareggio case-sensitive,
     * risultando coerente con Aula::equals(Object).
     *
     * @param[in] a1 prima aula da confrontare
     * @param[in] a2 seconda aula da confrontare
     *
     * @pre @p a1 != null
     * @pre @p a2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p a1 precede @p a2, @c 0 se hanno lo stesso codice,
     *         valore positivo altrimenti
     *
     * @see Aula#equals(Object)
     */
    public static int perCodice(Aula a1, Aula a2) {
        int cmp = a1.getCodice().compareToIgnoreCase(a2.getCodice());
        if (cmp != 0) {
            return cmp;
        }
        return a1.getCodice().compareTo(a2.getCodice());
    }

    /**
     * @brief Confronta due aule secondo l'ordine strutturale predefinito.
     *
     * Applica in cascata i criteri: edificio, piano, nome, capienza e codice.
     *
     * @param[in] a1 prima aula da confrontare
     * @param[in] a2 seconda aula da confrontare
     *
     * @pre @p a1 != null
     * @pre @p a2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p a1 precede @p a2, @c 0 se equivalenti,
     *         valore positivo altrimenti
     */
    public static int perOrdinePredefinito(Aula a1, Aula a2) {
        int cmp = perEdificio(a1, a2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perPiano(a1, a2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perNome(a1, a2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perCapienza(a1, a2);
        if (cmp != 0) {
            return cmp;
        }

        return perCodice(a1, a2);
    }
}