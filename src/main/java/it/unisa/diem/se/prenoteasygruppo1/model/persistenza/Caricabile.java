/**
 * @file Caricabile.java
 * @brief Questo file contiene la dichiarazione dell'interfaccia Caricabile.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;

/**
 * @interface Caricabile
 * @brief Interfaccia per gli oggetti che supportano il caricamento da righe CSV.
 * 
 * @details L'interfaccia Caricabile definisce il contratto per le classi applicative 
 * e di gestione (come @c GestoreDocenti, @c GestoreAule e @c GestorePrenotazioni) che 
 * supportano il popolamento dello stato in memoria a partire da righe di testo in formato CSV.
 *
 * @see Scrivibile
 * @see GestoreCaricamenti
 */
public interface Caricabile {
    /**
    * @brief Converte una riga di testo formattata in CSV nello stato di un oggetto o elemento in memoria.
    * 
    * @details Analizza la stringa ricevuta in ingresso, ne esegue il parsing dei campi 
    * e aggiorna la collezione o lo stato dell'oggetto chiamante. 
    * 
    * @param[in] row La riga di testo CSV da convertire.
    *
    * @pre @p row non deve essere @c null né una stringa vuota.
    * 
    * @post Se restituisce @c true, l'elemento rappresentato nella riga è stato correttamente 
    * istanziato ed aggiunto allo stato in memoria.
    * @post Se restituisce @c false, lo stato della classe rimane inalterato e la riga viene 
    * segnalata come non valida.
    * 
    * @return @c true se il parsing e il caricamento della riga sono avvenuti con successo; 
    *         @c false se la riga è malformata, incompleta o non valida.
    * 
    * @see Scrivibile
    * @see GestoreCaricamenti::carica(String, Caricabile) 
    */
    boolean fromRow(String row);
}
