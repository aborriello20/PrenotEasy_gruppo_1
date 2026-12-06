/**
 * @file RisolutoreAule.java
 * @brief L'interfaccia per trovare un'aula conoscendo il suo codice.
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

/**
 * @brief Risolve il codice resttuendo l'oggetto Aula corrispondente.
 *
 * Questa interfaccia Serve a chi deve ricostruire l'associazione tra le 
 * prenotazioni e le aule partendo dal solo codice
 * 
 * @see IntGestorePrenotazioni
 * @see Aula
 */
public interface RisolutoreAule {
    /**
     * @brief Restituisce l'aula con il codice indicato.
     *
     * @param[in] codice codice univoco dell'aula da cercare. Questo parametro non deve essere nullo
     * @return l'aula con il codice dato, oppure @c null se essa non è registrata
     */
    Aula getAuleConCodice(String codice);
}
