/**
 * @file NodoAlberoAule.java
 * @brief L'interfaccia comune dei nodi della struttura ad albero delle aule.
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;


import java.util.List;

/**
 * @brief Un nodo della struttura ad albero delle aule.
 *
 * Permette di trattare in modo uniforme i nodi dell'albero (per
 * visualizzarli).
 * Le aule sono sempre foglie.
 *
 * @see Aula
 */
public interface NodoAlberoAule {
    /**
     * @brief Restituisce l'etichetta con cui il nodo viene mostrato.
     *
     * @post il risultato è diverso da @c null
     *
     * @return il testo che rappresenta il nodo
     */
    String getEtichetta();
    
    /**
     * @brief Restituisce i figli del nodo.
     *
     * Per un nodo foglia la lista è vuota.
     *
     * @post il risultato è diverso da @c null
     * @post se il nodo è una foglia, il risultato è una lista vuota
     * @post la struttura dell'albero non viene modificata
     *
     * @return la lista dei figli diretti del nodo
     */
    List<NodoAlberoAule> getFigli();
}
