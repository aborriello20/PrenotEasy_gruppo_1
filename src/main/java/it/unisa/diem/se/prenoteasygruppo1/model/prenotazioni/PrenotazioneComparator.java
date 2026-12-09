/**
 * @file PrenotazioneComparator.java
 * @brief La classe fornisce i criteri per il confronto tra due istanze di Prenotazione,
 * utilizzati per l'ordinamento delle prenotazioni.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.AulaComparator;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.DocenteComparator;


public final class PrenotazioneComparator {

    /**
     * @brief Costruttore privato per impedire l'istanziazione della classe di utilità.
     */
    private PrenotazioneComparator() {
    }

    /**
     * @brief Confronta due prenotazioni in base alla data.
     *
     * Il confronto viene effettuato in ordine cronologico crescente.
     *
     * @param[in] p1 prima prenotazione da confrontare
     * @param[in] p2 seconda prenotazione da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p p1 precede @p p2, @c 0 se hanno la stessa data,
     *         valore positivo altrimenti
     */
    public static int perData(Prenotazione p1, Prenotazione p2) {
        return p1.getData().compareTo(p2.getData());
    }

    /**
     * @brief Confronta due prenotazioni in base all'orario di inizio.
     *
     * Il confronto viene effettuato in ordine cronologico crescente.
     *
     * @param[in] p1 prima prenotazione da confrontare
     * @param[in] p2 seconda prenotazione da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p p1 inizia prima di @p p2, @c 0 se iniziano
     *         alla stessa ora, valore positivo altrimenti
     */
    public static int perOraInizio(Prenotazione p1, Prenotazione p2) {
        return p1.getOraInizio().compareTo(p2.getOraInizio());
    }

    /**
     * @brief Confronta due prenotazioni in base all'orario di fine.
     *
     * Il confronto viene effettuato in ordine cronologico crescente.
     *
     * @param[in] p1 prima prenotazione da confrontare
     * @param[in] p2 seconda prenotazione da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se @p p1 termina prima di @p p2, @c 0 se terminano
     *         alla stessa ora, valore positivo altrimenti
     */
    public static int perOraFine(Prenotazione p1, Prenotazione p2) {
        return p1.getOraFine().compareTo(p2.getOraFine());
    }

    /**
     * @brief Confronta due prenotazioni in base all'aula associata.
     *
     * Delega il confronto all'ordine strutturale predefinito definito in
     * AulaComparator (edificio, piano, nome, capienza, codice).
     *
     * @param[in] p1 prima prenotazione da confrontare
     * @param[in] p2 seconda prenotazione da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se l'aula di @p p1 precede quella di @p p2,
     *         @c 0 se equivalenti, valore positivo altrimenti
     *
     * @see AulaComparator#perOrdinePredefinito(Aula, Aula)
     */
    public static int perAula(Prenotazione p1, Prenotazione p2) {
        return AulaComparator.perOrdinePredefinito(p1.getAula(), p2.getAula());
    }

    /**
     * @brief Confronta due prenotazioni in base al docente titolare.
     *
     * Delega il confronto all'ordine anagrafico predefinito definito in
     * DocenteComparator (cognome, nome, email).
     *
     * @param[in] p1 prima prenotazione da confrontare
     * @param[in] p2 seconda prenotazione da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se il docente di @p p1 precede quello di @p p2,
     *         @c 0 se equivalenti, valore positivo altrimenti
     *
     * @see DocenteComparator#perOrdinePredefinito(Docente, Docente)
     */
    public static int perDocente(Prenotazione p1, Prenotazione p2) {
        return DocenteComparator.perOrdinePredefinito(p1.getDocente(), p2.getDocente());
    }

    /**
     * @brief Confronta due prenotazioni in base alla tipologia di attività.
     *
     * Il confronto segue l'ordine di dichiarazione definito nell'enumerazione
     * TipoAttivita (LEZIONE, LABORATORIO, SEMINARIO, ESAME, CONFERENZA, ALTRO).
     *
     * @param[in] p1 prima prenotazione da confrontare
     * @param[in] p2 seconda prenotazione da confrontare
     *
     * @pre @p p1 != null
     * @pre @p p2 != null
     * @post Lo stato interno degli oggetti confrontati rimane del tutto inalterato.
     *
     * @return valore negativo se il tipo di @p p1 precede quello di @p p2,
     *         @c 0 se hanno lo stesso tipo, valore positivo altrimenti
     *
     * @see TipoAttivita
     */
    public static int perTipoAttivita(Prenotazione p1, Prenotazione p2) {
        return p1.getTipoAttivita().compareTo(p2.getTipoAttivita());
    }

    /**
     * @brief Confronta due prenotazioni in base al nome dell'attività.
     *
     * Il confronto viene effettuato in ordine alfabetico case-insensitive.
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
     */
    public static int perNomeAttivita(Prenotazione p1, Prenotazione p2) {
        return p1.getNomeAttivita().compareToIgnoreCase(p2.getNomeAttivita());
    }

    /**
     * @brief Confronta due prenotazioni secondo l'ordine cronologico e strutturale predefinito.
     *
     * Applica in cascata i criteri: data, ora di inizio, ora di fine, aula,
     * docente, tipo di attività e nome dell'attività (con spareggio finale
     * case-sensitive per garantire piena coerenza con Prenotazione::equals(Object)).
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
     * @see Prenotazione#equals(Object)
     */
    public static int perOrdinePredefinito(Prenotazione p1, Prenotazione p2) {
        int cmp = perData(p1, p2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perOraInizio(p1, p2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perOraFine(p1, p2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perAula(p1, p2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perDocente(p1, p2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perTipoAttivita(p1, p2);
        if (cmp != 0) {
            return cmp;
        }

        cmp = perNomeAttivita(p1, p2);
        if (cmp != 0) {
            return cmp;
        }

        return p1.getNomeAttivita().compareTo(p2.getNomeAttivita());
    }
}