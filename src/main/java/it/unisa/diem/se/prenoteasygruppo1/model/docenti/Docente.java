package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.NodoAlberoAule;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;
import java.util.Objects;

/**
 * @file Docente.java
 * @brief Questo file contiene la dichiarazione della classe Docente.
 * 
 * @details La classe Docente rappresenta un'entità di dominio che modella le informazioni 
 * anagrafiche di un docente universitario. Ogni istanza è caratterizzata da nome, cognome 
 * e da un indirizzo email univoco che funge da identificatore primario. 
 * Implementa l'interfaccia @ref Scrivibile per supportare il salvataggio dello stato dell'oggetto in formato CSV.
 */


/**
 * @brief Un singolo Docente
 * 
 * I docenti sono caratterizzati da un nome, un cognome e una email univoca e non modificabile
 * 
 * @invariant capienza > 0
 * 
 * @note La email non può essere modificata.
 * Due Docenti sono uguali se le email sono uguali.
 * 
 * @see Scrivibile
 */
public class Docente implements Scrivibile {

    private String nome; ///< nome del docente.
    private String cognome; ///< cognome del docente.
    private final String email; ///< readOnly, unique: L'indirizzo email del docente, utilizzato come identificatore univoco e immutabile.

    /**
     * @brief Costruisce un'istanza della classe Docente con le informazioni anagrafiche specificate.
     * 
     * @param[in] nome Il nome del docente.
     * @param[in] cognome Il cognome del docente.
     * @param[in] email L'indirizzo email del docente, utilizzato come identificatore univoco primario.
     * 
     * @pre @p nome non deve essere @c null né una stringa vuota.
     * @pre @p cognome non deve essere @c null né una stringa vuota.
     * @pre @p email non deve essere @c null né una stringa vuota.
     * 
     * @post L'istanza di @ref Docente viene creata con i dati forniti.
     * @post L'attributo @p email è impostato in modo immutabile. 
    */
    public Docente(String nome, String cognome, String email) {
        // TODO
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
    }

    /**
     * @brief Restituisce il nome del docente.
     * 
     * @return Una @c String contenente il nome del docente.
     * 
     * @post Lo stato interno dell'oggetto rimane del tutto inalterato.
     */
    public String getNome() {
        // TODO
        return null;
    }

    /**
     * @brief Restituisce il cognome del docente.
     * 
     * @return Una @c String contenente il cognome del docente.
     * 
     * @post Lo stato interno dell'oggetto rimane del tutto inalterato.
     */
    public String getCognome() {
        // TODO
        return null;
    }

    /**
     * @brief Restituisce l'indirizzo email del docente.
     * 
     * @return Una @c String contenente l'indirizzo email del docente, identificatore primario.
     * 
     * @post Lo stato interno dell'oggetto rimane del tutto inalterato.
     */
    public String getEmail() {
        // TODO
        return null;
    }

    /**
     * @brief Imposta o aggiorna il nome del docente.
     * 
     * @param[in] nome Il nuovo nome da assegnare al docente.
     * 
     * @pre @p nome non deve essere @c null né una stringa vuota.
     * 
     * @post Il nome del docente viene aggiornato con il valore fornito in @p nome.
     */
    void setNome(String nome) {
        // TODO
    }

    /**
     * @brief Imposta o aggiorna il cognome del docente.
     * 
     * @param[in] cognome Il nuovo cognome da assegnare al docente.
     * 
     * @pre @p cognome non deve essere @c null né una stringa vuota.
     * 
     * @post Il cognome del docente viene aggiornato con il valore fornito in @p cognome.
     */
    void setCognome(String cognome) {
        // TODO
    }

    /**
     * @copydoc Scrivibile::getIntestazione
     */
    @Override
    public String getIntestazione() {
        // TODO
        return null;
    }

    /**
     * @copydoc Scrivibile::toRow
     */
    @Override
    public String toRow() {
        // TODO
        return null;
    }

    /**
     * @brief Confronta questo docente con un altro oggetto per verificarne l'uguaglianza.
     * 
     * @details Due istanze di @ref Docente sono considerate uguali se e solo se possiedono 
     *          lo stesso indirizzo email, che funge da identificatore univoco primario.
     * 
     * @param[in] obj L'oggetto da confrontare con l'istanza corrente.
     * 
     * @post Lo stato interno dell'oggetto rimane del tutto inalterato.
     * 
     * @return @c true se l'oggetto specificato è un'istanza di @ref Docente e ha la stessa email; 
     *         @c false altrimenti.
     */
    @Override
    public boolean equals(Object obj) {
        // TODO
        return super.equals(obj);
    }

    /**
     * @brief Restituisce il valore di hash code per l'oggetto Docente.
     * 
     * @details Il calcolo dell'hash code è basato esclusivamente sull'attributo @p email, 
     *          in coerente accordo con l'implementazione del metodo @ref equals.
     * 
     * @post Lo stato interno dell'oggetto rimane del tutto inalterato.
     * 
     * @return Un valore @c int che rappresenta l'hash code dell'oggetto.
     */
    @Override
    public int hashCode() {
        // TODO
        return Objects.hash(email);
    }
}