/**
 * @file GestoreDocenti.java
 * @brief Questo file contiene la dichiarazione della classe GestoreDocenti.
 * 
 * @details La classe GestoreDocenti si occupa della gestione in memoria della collezione dei docenti, 
 * offrendo funzionalità di inserimento, modifica, ricerca e rimozione. 
 * Mantiene la coerenza dei dati coordinandosi con la gestione delle prenotazioni per la cancellazione 
 * a cascata ed implementa l'interfaccia @ref Caricabile per supportare il caricamento sequenziale da file CSV.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Caricabile;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.GestoreSalvataggi;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntPrenotazioniDocenti;
import java.util.ArrayList;
import java.util.List;



/**
 * @brief Gestisce l'insieme dei Docenti e mantiene la coerenza con l'archivio (senza interagire col file system).
 *
 * I docenti sono memorizzati in una collezione. 
 * Ogni modifica all'elenco dei docenti deve essere salvata. 
 * Questa classe sa come interpretare una riga che rappresenta un Docente, tramite fromRow().
 *
 * Per rimuovere le prenotazioni di un Docente eliminato, il gestore si appoggia a IntPrenotazioniDocenti.
 *
 * @invariant i docenti registrati hanno email distinte
 *
 * @see IntGestoreDocenti
 * @see Caricabile
 * @see IntPrenotazioniDocenti
 */
public class GestoreDocenti implements IntGestoreDocenti, Caricabile {

    private String nomeFile; ///< Il percorso o nome del file CSV utilizzato per la persistenza dei dati dei docenti.

    /**
     * @brief La lista in memoria contenente i docenti gestiti dal sistema.
     * @details Modella la relazione di composizione verso le istanze della classe @ref Docente.
     */
    private final List<Docente> docenti;

    /**
     * @brief Riferimento all'interfaccia per la gestione delle prenotazioni associate ai docenti.
     * @details Utilizzato per garantire la coerenza dei dati ed effettuare la cancellazione a cascata.
     */
    private final IntPrenotazioniDocenti prenotazioni;

    /**
     * @brief Costruisce una nuova istanza della classe GestoreDocenti.
     * 
     * @param[in] prenotazioni Riferimento all'interfaccia per la gestione delle prenotazioni dei docenti.
     * @param[in] nomeFile Il percorso o nome del file CSV utilizzato per il salvataggio ed il caricamento dei dati.
     * 
     * @pre @p prenotazioni non deve essere @c null.
     * @pre @p nomeFile non deve essere @c null né una stringa vuota.
     * 
     * @post L'istanza di @ref GestoreDocenti viene creata e la collezione dei docenti viene inizializzata vuota.
     */
    public GestoreDocenti(IntPrenotazioniDocenti prenotazioni, String nomeFile) {
        this.docenti = new ArrayList<>();
        this.prenotazioni = prenotazioni;
        this.nomeFile = nomeFile;
    }

    /**
     * @brief Salva lo stato attuale della lista dei docenti sul file CSV.
     * 
     * @details Invoca la procedura di persistenza per sovrascrivere il file specificato 
     *          in @p nomeFile con i dati aggiornati contenuti nella lista dei docenti.
     * 
     * @post Se restituisce @c true, lo stato della lista in memoria è stato correttamente scritto su file.
     * @post Lo stato della lista in memoria rimane inalterato.
     * 
     * @return @c true se l'operazione di salvataggio su file è riuscita; @c false in caso di errore di I/O.
     */
    private boolean salva() {
        return GestoreSalvataggi.salva(nomeFile, docenti);
    }

    /**
     * @copydoc RisolutoreDocenti::getDocentiConEmail(String)
     */
    @Override
    public Docente getDocentiConEmail(String email) {
        int index = docenti.indexOf(new Docente("temp", "temp", email));
        if (index == -1)
            return null;
        return docenti.get(index);
    }

    /**
     * @brief Inserisce un docente nella collezione in memoria senza effettuare il salvataggio su file.
     * 
     * @details Metodo di utilità interno utilizzato sia dal metodo pubblico di aggiunta 
     *          sia dalla procedura di caricamento da file CSV.
     * 
     * @param[in] docente L'istanza di @ref Docente da inserire nella collezione.
     * 
     * @pre @p docente non deve essere @c null.
     * 
     * @post Se restituisce @c true, l'oggetto @p docente viene aggiunto alla lista dei docenti in memoria.
     * 
     * @return @c true se l'inserimento in memoria ha avuto successo;
     *         @c false se il docente è già presente, se già esiste un docente con quella mail o se si verifica un errore.
     */
    private boolean inserisci(Docente docente) {
        if (docenti.contains(docente))
            return false;
        return docenti.add(docente);
    }

    // metodi IntGestoreDocenti
    /**
     * @copydoc IntGestoreDocenti::addDocente(Docente)
     * @details aggiunge il docente in memoria, aggiorna il file CSV. 
     */
    @Override
    public boolean addDocente(Docente docente) {
        boolean flag = inserisci(docente);
        if (flag)
            flag = salva();
        return flag;

    }

    /**
     * @copydoc IntGestoreDocenti::modificaDocente(Docente, String, String) 
     * @details Aggiorna il docente in memoria (riflettendosi implicitamente sulle prenotazioni che vi fanno riferimento) ed aggiorna il file CSV.
     */
    @Override
    public boolean modificaDocente(Docente docenteVecchio, String nuovoNome, String nuovoCognome) {
        if (docenti.contains(docenteVecchio) && nuovoNome!=null && nuovoCognome!=null){
            docenteVecchio.setNome(nuovoNome);
            docenteVecchio.setCognome(nuovoCognome);
            return salva();
        }else 
            return false;
    }

    /**
     * @copydoc IntGestoreDocenti::removeDocente(Docente)
     * @details Rimuove il docente dalla memoria, elimina a cascata le relative prenotazioni ed aggiorna il file CSV. 
     */
    @Override
    public boolean removeDocente(Docente docente) {
        if (docenti.remove(docente)){
            prenotazioni.removePrenotazioni(docente);
            return salva();
        }else 
            return false;
    }

    /**
     * @copydoc IntGestoreDocenti::getDocentiConNome(String)
     */
    @Override
    public List<Docente> getDocentiConNome(String nome) {
        List<Docente> docentiConNome = new ArrayList<>();
        if (nome == null || docenti.isEmpty()) {
            return docentiConNome;
        }

        String filtro = nome.toLowerCase();

        for (Docente d : docenti) {
            if (d.getNome() != null && d.getNome().toLowerCase().contains(filtro)) {
                docentiConNome.add(d);
            }
        }
        docentiConNome.sort(new DocenteComparator());
        return docentiConNome;
    }

    /**
     * @copydoc IntGestoreDocenti::getDocentiConCognome(String)
     */
    @Override
    public List<Docente> getDocentiConCognome(String cognome) {
        List<Docente> docentiConCognome = new ArrayList<>();
        if (cognome == null || docenti.isEmpty()) {
            return docentiConCognome;
        }

        String filtro = cognome.toLowerCase();

        for (Docente d : docenti) {
            if (d.getCognome() != null && d.getCognome().toLowerCase().contains(filtro)) {
                docentiConCognome.add(d);
            }
        }
        docentiConCognome.sort(new DocenteComparator());
        return docentiConCognome;
    }

    /**
     * @copydoc IntGestoreDocenti::getDocenti
     */
    @Override
    public List<Docente> getDocenti() {
        docenti.sort(new DocenteComparator());
        return docenti;
    }

    /**
     * @copydoc Caricabile::fromRow(String)
     */
    @Override
    public boolean fromRow(String row) {
        //verifico che la String passata non sia null
        if (row == null) return false;
        
        String[] campi = row.split(";");
        //verifico che esistano 3 capi e che nessuno di questi sia null
        if (campi.length !=3 || 
            campi[0].isEmpty() || campi[1].isEmpty() || campi[2].trim().isEmpty()) return false;
        
        //nome e cognome possono contenere spazi, email no (per questo invoco trim())
        Docente d = new Docente(campi[0], campi[1], campi[2].trim());
        
        //inserisco SENZA SALVARE il Docente nella collezione
        return inserisci(d);
    }
}