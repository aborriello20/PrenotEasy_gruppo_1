/**
 * @file RisolutoreDocenti.java
 * @brief Questo file contiene la dichiarazione dell'interfaccia RisolutoreDocenti.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

/**
 * @interface RisolutoreDocenti
 * @brief Interfaccia per il recupero di un docente tramite indirizzo email.
 * 
 * @details L'interfaccia RisolutoreDocenti definisce il contratto per la ricerca 
 * di un'istanza della classe @ref Docente a partire dal suo identificatore univoco (email).
 *
 * @see Docente
 */
public interface RisolutoreDocenti {
   
    /**
     * @brief Restituisce il docente associato all'indirizzo email specificato.
     * 
     * @param[in] email L'indirizzo email del docente da ricercare.
     * 
     * @pre @p email non deve essere @c null né una stringa vuota.
     * 
     * @post Lo stato interno del sistema e della collezione dei dati rimane del tutto inalterato.
     * 
     * @return Il riferimento all'oggetto @ref Docente corrispondente all'email fornita; 
     *         @c null se non esiste alcun docente associato a tale email.
     */
    Docente getDocentiConEmail(String email);
}