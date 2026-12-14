/**
 * @file GestoreAule.java
 * @brief La classe che gestisce una collezione di edifici.
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;


import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Caricabile;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.GestoreSalvataggi;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntPrenotazioniAule;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @brief Gestisce l'insieme delle aule e mantiene la coerenza con l'archivio.
 *
 * Le aule sono organizzate in una struttura ad albero (edificio, piano,
 * aula) di cui GestoreAule la classe è proprietaria. Ogni modifica all'albero 
 * deve essere salvata. Questa classe sa come interpretare 
 * una riga che rappresenta un'aula, tramite fromRow().
 *
 * Per sapere quali aule sono occupate in una fascia oraria e per rimuovere
 * le prenotazioni di un'aula eliminata, il gestore si appoggia a
 * IntPrenotazioniAule.
 *
 * @invariant le aule registrate hanno codici distinti
 * @invariant l'edificio e il piano di ogni aula coincidono con la sua
 *            posizione nell'albero
 * @invariant ogni aula registrata ha capienza maggiore di zero
 * @invariant ogni edificio non è mai vuoto
 * @invariant il suo riferimento alle prenotazioni non è mai @c null
 *
 * @see IntGestoreAule
 * @see Caricabile
 * @see IntPrenotazioniAule
 * @see Edificio
 */
public class GestoreAule implements IntGestoreAule, Caricabile {

    /** Il percorso del file su cui vengono salvate le aule. */
    private String nomeFile;

    /** La collezione di edifici*/
    private final List<Edificio> edifici = new ArrayList<>();

    /** Gestore delle prenotazioni delle aule */
    private final IntPrenotazioniAule prenotazioni;

    /**
     * @brief Costruttore.
     *
     * Il gestore nasce vuoto. Può essere popolato dal file
     * con fromRow(), oppure dal controller con addAula().
     *
     *
     * @param[in] prenotazioni gestore delle prenotazioni, utile per conoscere
     *                     le aule occupate e per rimuovere le prenotazioni
     *                     di un'aula eliminata
     * @param nomeFile     percorso del file delle aule
     */
    public GestoreAule(IntPrenotazioniAule prenotazioni, String nomeFile) {
        
        this.prenotazioni = prenotazioni;
        this.nomeFile = nomeFile;
    }

    // metodi privati
    /**
     * @brief Inserisce un'aula nell'albero, senza salvare.
     *
     * Contiene la sola logica di inserimento ed è condivisa da addAula()
     * e da fromRow(). Se l'edificio o il piano dell'aula non esistono
     * ancora nell'albero, vengono creati.
     *
     * @param[in] aula aula da inserire.
     * 
     * @pre @p aula diverso da @c null.
     * 
     * @post se il risultato è @c true, l'aula compare nell'albero in
     *       corrispondenza del suo edificio e del suo piano.
     * @post se il risultato è @c false, lo stato del gestore non è cambiato.
     * 
     * @return @c true se l'aula è stata inserita, @c false altrimenti.
     */
    private boolean inserisci(Aula aula) {
    if (getAulaConCodice(aula.getCodice()) != null) {
            return false;
        }

        for (Edificio e : edifici) {
            if (e.getNome().equals(aula.getEdificio())) {
                return e.addAula(aula);
            }
        }

        Edificio nuovoEdificio = new Edificio(aula.getEdificio());
        if (nuovoEdificio.addAula(aula)) {
            edifici.add(nuovoEdificio);
            return true;
        }
        return false;    
    }

    /**
     * @brief Salva lo stato corrente delle aule su file.
     *
     * Scrive nel file indicato da @c nomeFile l'intestazione e una riga per
     * ogni aula, nel formato definito da Scrivibile.
     *
     * @return @c true se il salvataggio è riuscito, @c false altrimenti
     *
     * @see Scrivibile
     */
    private boolean salva() {
        return GestoreSalvataggi.salva(nomeFile, getAule());
    }
    
    /**
     * @copydoc RisolutoreAule::getAulaConCodice(String)
     */
    @Override
    public Aula getAulaConCodice(String codice) {
        for (Edificio e: edifici) {
            for (Aula a: e.getAule()){
                if (a.getCodice().equals(codice)) {
                    return a;
                }
            
            }
        }
        return null;
    }

    // metodi IntGestoreAule
    /**
     * @copydoc IntGestoreAule::getAule()
     */
    @Override
    public List<Aula> getAule() {
        List<Aula> aule = new ArrayList<>();
        for (Edificio e: edifici) {
            aule.addAll(e.getAule());
        }
        aule.sort(new AulaComparator());
        return aule;
    }

    /**
     * @copydoc IntGestoreAule::getAuleConNome(String)
     */
    @Override
    public List<Aula> getAuleConNome(String nome) {
        List<Aula> auleConNome = new ArrayList<>();
        String filtro = nome.toLowerCase();
        for (Aula a: getAule()) {
            if (a.getNome().toLowerCase().contains(filtro)){
                auleConNome.add(a);
            }
        }
        auleConNome.sort(new AulaComparator());
        return auleConNome;
    }

    /**
     * @copydoc IntGestoreAule::getAuleConCapienzaMinima(int)
     */
    @Override
    public List<Aula> getAuleConCapienzaMinima(int capienza) {
        List<Aula> auleConCapienza = new ArrayList<>();

        for (Aula a: getAule()) {
            if (a.getCapienza() >= capienza){
                    auleConCapienza.add(a);
            }
        
        }
        auleConCapienza.sort(new AulaComparator());
        return auleConCapienza;
    }

    /**
     * @copydoc IntGestoreAule::getAuleIn(String)
     */
    @Override
    public List<Aula> getAuleIn(String edificio) {
        for (Edificio e: edifici) {
            if (e.getNome().equals(edificio)) {
                List<Aula> auleIn = e.getAule();
                auleIn.sort(new AulaComparator());
                return auleIn;
            }
        }
        return new ArrayList<>();
    }

    /**
     * @copydoc IntGestoreAule::getAuleIn(String,int)
     */
    @Override
    public List<Aula> getAuleIn(String edificio, int piano) {
        for (Edificio e : edifici) {
                if (e.getNome().equals(edificio)) {
                    Piano p = e.getPiano(piano);
                    if (p != null) {
                        List<Aula> auleIn = p.getAule();
                        auleIn.sort(new AulaComparator());
                        return auleIn;
                    }
                    return new ArrayList<>();
                }
            }
            return new ArrayList<>();
    }

    /**
     * @copydoc IntGestoreAule::getAuleDisponibili(LocalDate,LocalTime,LocalTime)
     */
    @Override
    public List<Aula> getAuleDisponibili(LocalDate data, LocalTime oraInizio,
                                         LocalTime oraFine) {
        List<Aula> disponibili = getAule();
        disponibili.removeAll(prenotazioni.getAuleOccupate(data, oraInizio, oraFine));
        disponibili.sort(new AulaComparator());
        return disponibili;
    }

    /**
     * @copydoc IntGestoreAule::getEdifici()
     */
    @Override
    public List<Edificio> getEdifici() {
        List<Edificio> edificiSorted = edifici;
        edificiSorted.sort(new EdificioComparator());
        return edificiSorted;
    }

    /**
     * @copydoc IntGestoreAule::addAula(Aula)
     */
    @Override
    public boolean addAula(Aula aula) {
        if (inserisci(aula)) {
            return salva();
        }
        return false;
    }

    /**
     * @copydoc IntGestoreAule::modificaAula(Aula, String, String, int, int)
     *
     * @pre @p aula diverso da @c null e l'aula è registrata nel gestore
     * @pre @p nuovaCapienza > 0
     * 
     * @post se il risultato è @c true, l'aula ha i nuovi valori ed è
     *       nella posizione corretta dell'albero
     * @post se il risultato è @c false, lo stato del gestore è identico
     *       a quello precedente alla chiamata
     */
    @Override
    public boolean modificaAula(Aula aula, String nuovoNome,
                                String nuovoEdificio, int nuovoPiano,
                                int nuovaCapienza) {
    
        if (aula == null || !getAule().contains(aula)
                || nuovoNome == null || nuovoEdificio == null || nuovaCapienza <= 0) {
            return false;
        }

        boolean spostata = !aula.getEdificio().equals(nuovoEdificio) || aula.getPiano() != nuovoPiano;

        if (spostata) {
            for (Edificio e : edifici) {
                if (e.getNome().equals(aula.getEdificio())) {
                    e.removeAula(aula);
                    if (e.getPiani().isEmpty()) {
                        edifici.remove(e);
                    }
                    break;
                }
            }
        }

        aula.setNome(nuovoNome);
        aula.setEdificio(nuovoEdificio);
        aula.setPiano(nuovoPiano);
        aula.setCapienza(nuovaCapienza);

        if (spostata) {
            inserisci(aula);
        }

        return salva();
    }
        
        
    /**
     * @copydoc IntGestoreAule::removeAula(Aula)
     */
    @Override
    public boolean removeAula(Aula aula) {
        if (!getAule().contains(aula)) {
        return false;
        }
        
        prenotazioni.removePrenotazioni(aula);
        
        for(Edificio e: edifici) {
            if (e.getNome().equals(aula.getEdificio())) {
                e.removeAula(aula);
                if(e.getPiani().isEmpty()) {
                    edifici.remove(e);
                }
                break;
            }
            
        }
        
        return salva();
    }

    // metodi Caricabile
    /**
     * @brief Aggiunge all'albero un'aula a partire da una riga del file.
     *
     * Costruisce un'Aula dai campi della riga e la inserisce nell'albero
     * con inserisci(), senza salvare il file.
     *
     * @post se il risultato è @c true, l'aula descritta dalla riga è
     *       registrata nel gestore.
     * @post se il risultato è @c false, lo stato del gestore non è cambiato.
     *
     * @param[in] row riga del file, nello stesso formato prodotto da Aula::toRow()
     * @return @c true se la riga è valida e l'aula è stata inserita,
     *         @c false altrimenti.
     *
     * @see Aula#toRow()
     */
    @Override
    public boolean fromRow(String row) {
        // verifico che la String passata non sia null
        if (row == null) return false;

        String[] campi = row.split(";");
        // verifico che esistano 5 campi e che i campi testuali non siano vuoti
        if (campi.length != 5 ||
            campi[0].trim().isEmpty() || campi[1].isEmpty() || campi[2].isEmpty()) {
            return false;
        }

        try {
            // converto piano e capienza e costruisco l'Aula (verifica capienza > 0)
            int piano = Integer.parseInt(campi[3].trim());
            int capienza = Integer.parseInt(campi[4].trim());
            Aula a = new Aula(campi[0].trim(), campi[1], campi[2], piano, capienza);

            // inserisco SENZA SALVARE l'Aula nell'albero
            return inserisci(a);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}