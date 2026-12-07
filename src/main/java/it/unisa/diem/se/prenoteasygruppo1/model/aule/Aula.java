/**
 * @file Aula.java
 * @brief Un'aula.
 *
 * Il file contiene la classe che rappresenta una singola aula, questa classe
 * è pensata per essere una foglia della struttura ad albero edificio/piano/aula.
 *
 * 
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;


import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/**
 * @brief Una singola aula
 * 
 * Le aule sono caratterizzate da un codice univoco e non modificabile, hanno
 * un nome, un edificio, un piano e una capienza.
 * 
 * @invariant capienza > 0
 * @invariant nessun campo ha valore @c null
 * 
 * @note Il codice non può essere modificato.
 * Due aule sono uguali se i codici sono uguali.
 * 
 * @see Scrivibile
 * @see NodoAlberoAule
 * 
 */
public class Aula implements Scrivibile, NodoAlberoAule {

    /** Codice univoco e non modificabile (sola lettura)*/
    private final String codice; 
    
    /** Nome rappresentativo dell'aula */
    private String nome;
    
    /** Nome dell'edificio dove si trova l'aula */
    private String edificio;
    
    /** Numero di piano in cui si trova l'aula */
    private int piano;
    
    /** Numero di posti disponibili, questo numero deve essere sempre >0 */
    private int capienza;

    /**
     * @brief Costruisce una nuova aula.
     *
     * 
     * @param[in] codice   Codice univoco e non modificabile (sola lettura)
     * @param[in] nome     Nome rappresentativo dell'aula
     * @param[in] edificio Nome dell'edificio dove si trova l'aula
     * @param[in] piano    Numero di piano in cui si trova l'aula
     * @param[in] capienza Numero di posti disponibili, deve essere sempre >0
     *
     * @throws IllegalArgumentException se @p capienza minore di 0
     */
    public Aula(String codice, String nome, String edificio,int piano, int capienza) {
        // TODO: verificare l'invariante capienza > 0
        this.codice = codice;
        this.nome = nome;
        this.edificio = edificio;
        this.piano = piano;
        
        if(capienza>0){
            this.capienza = capienza;
        } else {
            throw new IllegalArgumentException("La capienza deve essere maggiore di 0");
        }
    }

    // metodi getter
    
    /**
     * @brief Restituisce il codice univoco dell'aula.
     * @return il codice dell'aula
     */
    public String getCodice() {
        return codice;
    }

    /**
     * @brief Restituisce il nome dell'aula.
     * @return il nome dell'aula
     */
    public String getNome() {
        return nome;
    }
    
    /**
     * @brief Restituisce l'edificio in cui si trova l'aula.
     * @return il nome dell'edificio
     */
    public String getEdificio() {
        return edificio;
    }
    
    
    /**
     * @brief Restituisce il numero di piano in cui si trova l'aula.
     * @return il numero del piano
     */
    public int getPiano() {
        return piano;
    }
    
    
    /**
     * @brief Restituisce la capienza dell'aula.
     * @return il numero di posti, sempre maggiore di zero
     */
    public int getCapienza() {
        return capienza;
    }

    // metodi setter (codice non modificabile)
    /**
     * @brief Modifica il nome dell'aula.
     * @param[in] nome nuovo nome dell'aula
     */
    void setNome(String nome) {
        this.nome=nome;
    }

    /**
     * @brief Modifica l'edificio dell'aula.
     *
     * @param[in] edificio nuovo edificio
     * @warning Cambiare edificio significa spostare quest'aula nell'albero delle aule. 
     * Questo è quello si cui si preoccupa @see IntGestoreAule 
     */
    void setEdificio(String edificio) {
        this.edificio=edificio;
    }

    /**
     * @brief Modifica il piano dell'aula.
     *
     * @param[in] piano nuovo piano
     * @warning Cambiare piano significa spostare quest'aula nell'albero delle aule. 
     * Questo è quello si cui si preoccupa @see IntGestoreAule
     */
    void setPiano(int piano) {
        this.piano=piano;
    }

    /**
     * @brief Modifica la capienza dell'aula.
     *
     * @param capienza nuova capienza, deve essere maggiore di zero
     * @throws IllegalArgumentException se @p capienza maggiore di 0(verifica dell'invariante ancora da implementare)
     */
    void setCapienza(int capienza) {
        // TODO: rispettare capienza > 0
        if(capienza>0){
            this.capienza=capienza;
        } else {
            throw new IllegalArgumentException("La capienza deve essere maggiore di 0");
        }
    }

    /**
     * @brief Restituisce l'intestazione del file di persistenza.
     * @return la (prima) riga di intestazione con i nomi dei campi
     * @see Scrivibile#getIntestazione()
     */
    @Override
    public String getIntestazione() {
        return "CODICE;NOME;EDIFICIO;PIANO;CAPIENZA";
    }

    /**
     * @copydoc Scrivibile::toRow()
     * 
     * 
     * La descrizione deve essere compatibile con CSV e separa i campi con il carattere ;
     * I campi sono nell'ordine: codice, nome, edificio, piano, capienz
     * 
     *
     */
    @Override
    public String toRow() {
        return codice+";"+nome+";"+edificio+";"+piano+";"+capienza;
    }

    /**
     * @copydoc NodoAlberoAule::getEtichetta()
     * 
     * L'etichetta deve mostrare il nome dell'aula e il suo codice
     * 
     * @return il nome dell'aula
     */
    @Override
    public String getEtichetta() {
        return nome + " - "+codice;
    }

    /**
     * @brief Restituisce i figli del nodo.
     *
     * Essedo le aule foglie dell'albero, la lista restituita è sempre vuota.
     *
     * @return una lista vuota
     * @see NodoAlberoAule#getFigli()
     */
    @Override
    public List<NodoAlberoAule> getFigli() {
        List<NodoAlberoAule> result = new LinkedList<>();
        return result;
    }

    /**
     * @brief Confronta questa aula con un altro oggetto.
     *
     * Due aule sono uguali se hanno lo stesso codice.
     *
     * @param[in] obj oggetto da confrontare
     * @return @c true se @p obj è un'aula con lo stesso codice,
     *         @c false altrimenti
     * @see #hashCode()
     */
    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(this==obj) return true;
        
        if(!(obj instanceof Aula)) return false;
        
        Aula a = (Aula) obj;
        
        return (this.codice).equals(a.codice);
    }

    /**
     * @brief Calcola l'hash dell'aula.
     *
     * Due aule generano lo stesso hashCode se hanno lo stesso codice
     *
     * @return il valore hash dell'aula
     * @see #equals(Object)
     */
    @Override
    public int hashCode() {
        return codice.hashCode();
    }
}
