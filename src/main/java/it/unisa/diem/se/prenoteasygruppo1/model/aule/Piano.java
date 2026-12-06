/**
 * @file Piano.java
 * @brief La classe che gestisce una collezione di aule dello stesso piano.
 *
 * @author Antonio
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;


import java.util.ArrayList;
import java.util.List;

/**
 * @brief Rappresenta un piano di un edificio e un nodo dell'albero delle aule.
 *
 *
 * @invariant il numero del piano non è modificabile
 * @invariant il piano non contiene due aule con lo stesso codice
 * @invariant ogni aula contenuta ha come piano il numero di questo piano
 *
 * @see NodoAlberoAule
 * @see Edificio
 * @see Aula
 */
public class Piano implements NodoAlberoAule {

    /** Numero del piano, non modificabile */
    private final int numero;

    /** Collezione di aule del piano */
    private final List<Aula> aule = new ArrayList<>();

    /**
     * @brief Costruttore
     * 
     * il piano nasce senza aule dentro
     *
     * @param numero numero del piano
     */
    public Piano(int numero) {
        // TODO
        this.numero = numero;
    }

    /**
     * @brief Restituisce il numero del piano.
     * @return il numero del piano
     */
    public int getNumero() {
        // TODO
        return 0;
    }

    /**
     * @brief Restituisce le aule del piano.
     * @return la lista delle aule, vuota se il piano non ne contiene
     */
    public List<Aula> getAule() {
        // TODO
        return null;
    }

    /**
     * @brief Aggiunge un'aula al piano.
     *
     * @pre @p aula != null
     * @pre il piano dell'aula coincide con il numero di questo piano
     * @post se il risultato è @c true, l'aula compare tra le aule del piano
     * @post se il risultato è @c false, il piano non è cambiato
     *
     * @param[in] aula aula da aggiungere
     * @return @c true se l'aula è stata aggiunta, @c false altrimenti
     */
    boolean addAula(Aula aula) {
        // TODO
        return false;
    }

    /**
     * @brief Rimuove un'aula dal piano.
     *
     * @pre @p aula != null
     * @post se il risultato è @c true, l'aula non compare più tra le aule
     *       del piano
     * @post se il risultato è @c false, il piano non è cambiato
     *
     * @param aula aula da rimuovere
     * @return @c true se l'aula è stata rimossa, @c false se non era presente
     */
    boolean removeAula(Aula aula) {
        // TODO
        return false;
    }

    // metodi NodoAlberoAule
    /**
     * @copydoc NodoAlberoAule::getEtichetta()
     *
     * Per un piano l'etichetta è basata sul suo numero.
     */
    @Override
    public String getEtichetta() {
        // TODO
        return null;
    }

     /**
     * @copydoc NodoAlberoAule::getFigli()
     *
     * I figli di un piano sono le sue aule.
     */
    @Override
    public List<NodoAlberoAule> getFigli() {
        // TODO
        return null;
    }
}
