/**
 * @file Edificio.java
 * @brief La classe che gestisce una collezione di piani dello stesso edificio.
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;



import java.util.*;

/**
 * @brief Rappresenta un edificio, nodo dell'albero delle aule.
 *
 * Un edificio è identificato dal nome e contiene dei piani (oggeti di classe Piano).
 *
 * I piani sono in composizione con l'edificio: vengono creati al bisogno
 * quando si aggiunge un'aula, non esistono al di fuori di esso e non vengono più referenziati se sono vuoti.
 *
 * @invariant il nome non è modificabile
 * @invariant l'edificio non contiene mai due piani con lo stesso numero
 * @invariant l'edificio non contiene mai piani vuoti
 * @invariant ogni aula contenuta ha come campo edificio il campo nome di questo edificio
 *
 * @see NodoAlberoAule
 * @see Piano
 * @see Aula
 */
public class Edificio implements NodoAlberoAule {

    /** Nome dell'edificio (sola lettura). */
    private final String nome;

    /** Collezione di piani dell'edificio */
    private final Map<Integer,Piano> piani;

    /**
     * @brief Costruttore.
     * 
     * L'oggetto nasce privo di piani
     *
     * @pre @p nome diverso da @c null
     *
     * @param nome nome dell'edificio
     */
    public Edificio(String nome) {
        this.piani= new TreeMap<>();
        this.nome = nome;
    }

   
    /**
     * @brief Restituisce il nome dell'edificio.
     * @return il nome dell'edificio
     */
    public String getNome() {
        return nome;
    }

    /**
     * @brief Restituisce i piani dell'edificio.
     * @return la copia della lista dei piani, vuota se l'edificio non contiene aule
     */
    public List<Piano> getPiani() {
        
        List<Piano> pianiSorted = new LinkedList<>(piani.values());
        pianiSorted.sort(new PianoComparator());
        return pianiSorted;
    }

    /**
     * @brief Restituisce il piano con il numero indicato.
     *
     * @param[in] numero numero del piano da cercare
     * @return il piano con il numero dato, oppure @c null se non esiste
     */
    public Piano getPiano(int numero) {
        return piani.get(numero);
    }

    /**
     * @brief Restituisce tutte le aule dell'edificio.
     *
     * Raccoglie le aule di tutti i piani.
     *
     * @return la lista delle aule dell'edificio, vuota se non ce ne sono
     */
    public List<Aula> getAule() {
        List<Aula> aule = new ArrayList<>();
        
        for(Piano p : piani.values()){
           aule.addAll(p.getAule());
        }
        return aule;
    }

    /**
     * @brief Aggiunge un'aula all'edificio.
     *
     * Individua il piano corretto in base al piano dell'aula, lo crea se
     * non esiste e delega a esso l'inserimento.
     *
     * @pre @p aula diverso da @c null
     * @pre l'edificio dell'aula coincide con il nome di questo edificio
     * @post se il risultato è @c true, l'aula compare nel piano corrispondente
     * @post se il risultato è @c false, l'edificio non è cambiato
     *
     * @param aula aula da aggiungere
     * @return @c true se l'aula è stata aggiunta, @c false altrimenti
     *         
     *
     * @see Piano
     */
    boolean addAula(Aula aula) {        
        int numeroPiano = aula.getPiano();
        boolean res;
        if(!this.piani.containsKey(numeroPiano)){
            Piano piano=new Piano(numeroPiano);
            res=piano.addAula(aula);
            this.piani.put(numeroPiano, piano);
        } else {
            res=this.piani.get(numeroPiano).addAula(aula);
        }
        
        
        return res;
    }

    /**
     * @brief Rimuove un'aula dall'edificio.
     *
     * Questo metodo si preoccupa di eliminare il piano dalla collezione se esso resta vuoto
     * 
     * @pre @p aula diverso da @c null
     * @post se il risultato è @c true, l'aula non compare più in nessun piano
     * @post se il risultato è @c false, l'edificio non è cambiato
     *
     * @param aula aula da rimuovere
     * @return @c true se l'aula è stata rimossa, @c false se non era presente
     */
    boolean removeAula(Aula aula) {
        int numeroPiano = aula.getPiano();
        if(!this.piani.containsKey(numeroPiano)){
            return false;
        }
        Piano piano=this.piani.get(numeroPiano);
        boolean res = piano.removeAula(aula);
        if (piano.getAule().isEmpty()){
            this.piani.remove(numeroPiano);
        }
        
        return res;
    }


    // metodi NodoAlberoAule
    /**
     * @copydoc NodoAlberoAule::getEtichetta()
     *
     * Per un edificio l'etichetta è il suo nome.
     */
    @Override
    public String getEtichetta() {
        
        return "Edificio "+this.nome;
    }

    /**
     * @copydoc NodoAlberoAule::getFigli()
     *
     * I figli di un edificio sono i suoi piani.
     */
    @Override
    public List<NodoAlberoAule> getFigli() {
        
        return new ArrayList<NodoAlberoAule>(this.piani.values());
    }
    
    /**
     * @brief Confronta questo edificio con un altro oggetto.
     *
     * Due edifici sono uguali se hanno lo stesso nome.
     *
     * @param[in] obj oggetto da confrontare
     * @return @c true se @p obj è un edificio con lo stesso nome,
     *         @c false altrimenti
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(getClass())) return false;

        Edificio temp = (Edificio)obj;
        return nome.equals(temp.nome);
    }

    /**
     * @brief Calcola l'hash dell'edificio.
     *
     * Due edifici generano lo stesso hashCode se hanno lo stesso nome.
     *
     * @return il valore hash dell'edificio
     */
    @Override
    public int hashCode() {
        return nome.hashCode();
    }
    
    /**
     * @brief Restituisce una stringa rappresentativa dell'edificio.
     *
     * 
     *
     * @return l'etichetta dell'edificio.
     */
    @Override
    public String toString(){
        return getEtichetta();
    }
}