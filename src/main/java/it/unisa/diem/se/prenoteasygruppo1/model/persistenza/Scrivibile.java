/**
 * @file Scrivibile.java
 * @brief Questo file contiene la dichiarazione dell'interfaccia Scrivibile.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;

/**
 * @interface Scrivibile
 * @brief Interfaccia per le entità serializzabili in formato CSV.
 * 
 * @details L'interfaccia Scrivibile definisce il contratto per le classi di entità di dominio
 * (come @c Aula, @c Docente e @c Prenotazione) che supportano il salvataggio dello stato in
 * memoria tramite righe di testo in formato CSV.
 *
 * @see Caricabile
 * @see GestoreSalvataggi
 */
public interface Scrivibile {

    /**
     * @brief Restituisce la stringa di intestazione da utilizzare come prima riga del file CSV. 
     * 
     * @details Definisce l'elenco dei nomi delle colonne corrispondenti agli attributi dell'entità, 
     * garantendo la corretta struttura della tabella CSV.
     * 
     * @post La stringa restituita non deve essere @c null né vuota e rappresenta la prima riga del file.
     * @post Lo stato interno dell'oggetto rimane del tutto inalterato.
     * 
     * @return Una @c String contenente i nomi dei campi separati da punto e virgola.
     * 
     * @note la String NON termina con il carattere di invio
     * 
     * @see Caricabile
     * @see GestoreSalvataggi::salva(String, List)
    */
    String getIntestazione();

    /**
    * @brief Converte lo stato attuale dell'oggetto in una riga di testo formattata in CSV.  
    *   
    * @details Estrae i valori degli attributi dell'istanza corrente e li converte
    * in una sequenza ordinata di valori separati da punto e virgola, pronta per il salvataggio su file.
    * 
    * @pre L'oggetto chiamante deve possedere uno stato interno valido e coerente.
    * 
    * @post La stringa restituita non è @c null e rappresenta la conversione CSV dello stato attuale.
    * @post Lo stato interno dell'oggetto rimane del tutto inalterato.
    * 
    * @return Una @c String formattata in CSV contenente i dati dell'oggetto.
    * 
    * @note la String NON termina con il carattere di invio
    * 
    * @see Caricabile
    * @see GestoreSalvataggi::salva(String, List) 
    */
    String toRow();

}