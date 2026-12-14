/** @file GestorePrenotazioni.java 
 *  @brief Questo file contiene la definizione della classe GestorePrenotazioni. 
 *  
 *  @details Gestisce la collezione delle prenotazioni del sistema PrenotEasy, verificando l'assenza di conflitti 
 *  orari sia per l'aula sia per il docente e garantendo la persistenza dei dati. 
 *  Implementa le interfacce @ref IntGestorePrenotazioni, @ref IntPrenotazioniAule, 
 *  @ref IntPrenotazioniDocenti e @ref Caricabile. 
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
//import it.unisa.diem.se.prenoteasygruppo1.model.aule.AulaComparator;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.RisolutoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.RisolutoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Caricabile;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.GestoreSalvataggi;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/** @class GestorePrenotazioni 
 *  @brief Classe concreta per la gestione ed il controllo di sovrapposizione delle prenotazioni. 
 *  
 *  @details Una prenotazione viene accettata ed inserita solo se sia l'aula sia il docente risultano liberi 
 *  nella fascia oraria specificata. Qualsiasi metodo che modifica la collezione si occupa di 
 *  aggiornare il file di salvataggio. 
 *  
 *  @note Prima di effettuare il caricamento dei dati da file è obbligatorio richiamare il metodo 
 *  @ref setRisolutori per consentire la risoluzione delle associazioni con aule e docenti. 
 */
public class GestorePrenotazioni implements IntGestorePrenotazioni,IntPrenotazioniAule, IntPrenotazioniDocenti, Caricabile {

    private String nomeFile; ///< Il percorso o il nome del file CSV per la persistenza delle prenotazioni.

    /**  
     * @brief La collezione in memoria delle istanze di @ref Prenotazione. 
     * 
     * @invariant La collezione mantiene negli stessi bucket prenotazioni 
     * che potenzialmente sono parte di una prenotazione ricorrente.
     * 
     * 
     */
    private final Map<Integer,ArrayList<Prenotazione>> prenotazioni;

    // associazioni verso i risolutori (1), impostate con setRisolutori
    private RisolutoreAule risolutoreAule; ///< Il risolutore per l'associazione con le istanze di @ref Aula.
    private RisolutoreDocenti risolutoreDocenti; ///< Il risolutore per l'associazione con le istanze di @ref Docente.

    /**
     * @brief Costruisce ed inizializza un nuovo oggetto GestorePrenotazioni. 
     *  
     * @param[in] nomeFile Il percorso del file CSV da utilizzare per la persistenza delle prenotazioni. 
     *  
     * @pre @p nomeFile non deve essere @c null né una stringa vuota. 
     *  
     * @post Viene creata un'istanza di @ref GestorePrenotazioni con la collezione delle prenotazioni vuota. 
     */    
    public GestorePrenotazioni(String nomeFile) {
        this.prenotazioni= new HashMap<>();
        this.nomeFile = nomeFile;
    }

    /** 
     * @brief Imposta i risolutori per le aule ed i docenti. 
     *  
     * @details Configura i riferimenti necessari per la risoluzione delle associazioni tra le prenotazioni, 
     * le istanze di @ref Aula e le istanze di @ref Docente. Deve essere invocato 
     * prima di eseguire il caricamento dei dati da file. 
     *  
     * @param[in] aule Il risolutore (@ref RisolutoreAule) per reperire le aule. 
     * @param[in] docenti Il risolutore (@ref RisolutoreDocenti) per reperire i docenti. 
     *  
     * @pre @p aule non deve essere @c null. 
     * @pre @p docenti non deve essere @c null. 
     *  
     * @post I riferimenti ai risolutori interni vengono associati alle istanze fornite. 
     */
    public void setRisolutori(RisolutoreAule aule, RisolutoreDocenti docenti) {
        this.risolutoreAule = aule;
        this.risolutoreDocenti = docenti;
    }

    /**
     * @brief Verifica se un docente è privo di prenotazioni nella fascia oraria e data specificate. 
     *  
     * @param[in] docente L'istanza di @ref Docente da controllare. 
     * @param[in] data La data in cui effettuare la verifica. 
     * @param[in] oraInizio L'orario di inizio della fascia oraria. 
     * @param[in] oraFine L'orario di fine della fascia oraria. 
     *  
     * @pre @p docente, @p data, @p oraInizio e @p oraFine non devono essere @c null. 
     * @pre @p oraInizio deve essere antecedente a @p oraFine. 
     *  
     * @return @c true se il docente è libero nella fascia oraria indicata; 
     *         @c false se ha già una prenotazione sovrapposta. 
     */
    private boolean docenteLiberoIn(Docente docente, LocalDate data,LocalTime oraInizio, LocalTime oraFine) {
        for (List<Prenotazione> lp: this.prenotazioni.values()){
            for(Prenotazione p: lp){
                if(p.getDocente().equals(docente) &&
                        p.getData().equals(data)&&
                        oraInizio.isBefore(p.getOraFine()) && 
                        p.getOraInizio().isBefore(oraFine)){
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * @brief Verifica se un'aula è priva di prenotazioni nella fascia oraria e data specificate. 
     *  
     * @param[in] aula L'istanza di @ref Aula da controllare. 
     * @param[in] data La data in cui effettuare la verifica. 
     * @param[in] oraInizio L'orario di inizio della fascia oraria. 
     * @param[in] oraFine L'orario di fine della fascia oraria. 
     *  
     * @pre @p aula, @p data, @p oraInizio e @p oraFine non devono essere @c null. 
     * @pre @p oraInizio deve essere antecedente a @p oraFine. 
     *  
     * @return @c true se l'aula è libera nella fascia oraria indicata; 
     *         @c false se è già prenotata. 
     */
    private boolean aulaLiberaIn(Aula aula, LocalDate data, LocalTime oraInizio, LocalTime oraFine) {
        for (List<Prenotazione> lp: this.prenotazioni.values()){
            for(Prenotazione p: lp){
                if(p.getAula().equals(aula) &&
                        p.getData().equals(data)&&
                        oraInizio.isBefore(p.getOraFine()) && 
                        p.getOraInizio().isBefore(oraFine)){
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * @brief Controlla se la prenotazione può essere aggiunta alla collezione.
     *  
     * 
     * @param[in] prenotazione un'istanza di @ref Prenotazione. 
     * 
     * @pre @p prenotazione non deve essere @c null. 
     * 
     * 
     * @return @c true se la prenotazione non collide con nessun'altra, @c false altrimenti. 
     */
    private boolean isAccettabile(Prenotazione prenotazione){
    
        LocalDate data= prenotazione.getData();
        LocalTime inizio= prenotazione.getOraInizio();
        LocalTime fine= prenotazione.getOraFine();
        return this.aulaLiberaIn(prenotazione.getAula(), data, inizio, fine) && this.docenteLiberoIn(prenotazione.getDocente(), data, inizio, fine);
    }
    

    /**
     * @brief Inserisce una nuova prenotazione nella collezione in memoria senza effettuare la persistenza su file. 
     * 
     * @details Usato internamente sia da @c addPrenotazione (che provvede successivamente al salvataggio) 
     * sia in fase di deserializzazione/caricamento da file (@ref fromRow). 
     * 
     * @param[in] prenotazione L'istanza di @ref Prenotazione da inserire. 
     * 
     * @pre @p prenotazione non deve essere @c null. 
     * 
     * @post Se l'inserimento ha successo, la prenotazione viene aggiunta all'elenco interno. 
     * 
     * @return @c true se l'inserimento nella lista in memoria ha avuto successo; @c false altrimenti. 
     */ 
    private boolean inserisci(Prenotazione prenotazione) {
        
        
            int chiave= this.calcolaChiave(prenotazione);
            if (this.prenotazioni.containsKey(chiave)){
                this.prenotazioni.get(chiave).add(prenotazione);
            }else{
                ArrayList<Prenotazione> al=new ArrayList<>();
                al.add(prenotazione);
                this.prenotazioni.put(chiave,al);
            }
            return true;
        
    }
    
    
     /**
     * @brief Calcola la chiave che la prenotazione deve avere nella mappa in cui è memorizzata
     * 
     * @details la chiave è rappresentativa di tutte le informazioni permanenti della prenotazione
     * e non inerenti ai suoi campi di data e ora
     * 
     * @param[in] prenotazione L'istanza di @ref Prenotazione da inserire. 
     * 
     * @pre @p prenotazione non deve essere @c null. 
     * 
     * @post la chiave non è un valore nullo
     * 
     * @return l'intero che la prenotazione deve avere per chiave
     */ 
    private int calcolaChiave(Prenotazione prenotazione){
        int hash=17;
        hash=hash*31+ prenotazione.getAula().hashCode() ;
        hash=hash*31+ prenotazione.getDocente().hashCode() ;
        hash=hash*31+ prenotazione.getNomeAttivita().hashCode() ;
        hash=hash*31+ prenotazione.getTipoAttivita().hashCode() ;
        return hash;
    }

    /** 
     * @brief Rende persistente la collezione delle prenotazioni salvandola nel file specificato. 
     * 
     * @details Riscrive il file indicato da @ref nomeFile sincronizzando lo stato attuale 
     * della lista delle prenotazioni in memoria. 
     * 
     * @post Il file di persistenza viene aggiornato con il contenuto attuale delle prenotazioni. 
     * 
     * @return @c true se la scrittura su file è avvenuta correttamente; @c false in caso di errore I/O.
     */
    private boolean salva() {        
        return GestoreSalvataggi.salva(nomeFile, this.getPrenotazioni() );
    }

    /** 
     * @copydoc IntGestorePrenotazioni::addPrenotazione(Prenotazione)
     */
    @Override
    public boolean addPrenotazione(Prenotazione prenotazione) {
       if (! this.isAccettabile(prenotazione)) return false;
       boolean flag=this.inserisci(prenotazione);
       if (!flag){
           return false;
       }
       return this.salva();
    }

    /** 
     * @copydoc IntGestorePrenotazioni::addPrenotazione(Prenotazione, LocalDate)
     */
    @Override
    public boolean addPrenotazione(Prenotazione prenotazione,LocalDate dataDiFine) {
        ArrayList<Prenotazione> al= new ArrayList<>();
        Docente doc= prenotazione.getDocente();
        Aula a=prenotazione.getAula();
        TipoAttivita ta= prenotazione.getTipoAttivita();
        String na=prenotazione.getNomeAttivita();
        LocalTime inizio = prenotazione.getOraInizio();
        LocalTime fine = prenotazione.getOraFine();
        for(LocalDate d= prenotazione.getData(); d.isBefore(dataDiFine)||d.equals(dataDiFine);d=d.plusDays(7)){
            Prenotazione p= new Prenotazione(doc,a,ta,na,d,inizio,fine);
            if(this.isAccettabile(p)){
                al.add(p);
            } else{
                return false;
            }
        }
        
        if (al.isEmpty()) return false;
        for (Prenotazione p : al){
            this.inserisci(p);
        }
        
      
        
        return this.salva();
    }

    /**
     * @copydoc IntGestorePrenotazioni::modificaPrenotazione
     */
    @Override
    public boolean modificaPrenotazione(Prenotazione prenotazione,
                                        Docente nuovoDocente, Aula nuovaAula,
                                        TipoAttivita nuovoTipoAttivita,
                                        String nuovoNomeAttivita,
                                        LocalDate nuovaData,
                                        LocalTime nuovaOraInizio,
                                        LocalTime nuovaOraFine) {
        if (!this.rimuovi(prenotazione)) return false;
        Prenotazione nuova = new Prenotazione(nuovoDocente, nuovaAula, nuovoTipoAttivita, nuovoNomeAttivita, nuovaData, nuovaOraInizio, nuovaOraFine);
        if (!this.isAccettabile(nuova)) {
            this.inserisci(prenotazione);
            return false;
        }
        if (!this.inserisci(nuova)) {
            this.inserisci(prenotazione);
            return false;
        }
        return this.salva();
    }
    
    /**
    * @brief Rimuove una prenotazione dalla mappa in memoria senza salvare su file.
    *
    * @details Calcola la chiave di bucket tramite @ref calcolaChiave(Prenotazione)
    * e rimuove l'elemento dalla lista associata; se il bucket rimane vuoto,
    * elimina anche la chiave dalla mappa.
    *
    * @param[in] prenotazione Prenotazione da rimuovere.
    *
    * @return @c true se la prenotazione era presente ed è stata rimossa;
    *         @c false altrimenti.
    */
    private boolean rimuovi(Prenotazione prenotazione) {
        int chiave = this.calcolaChiave(prenotazione);
        List<Prenotazione> bucket = this.prenotazioni.get(chiave);
        if (bucket == null) return false;
        if (!bucket.remove(prenotazione)) return false;
        if (bucket.isEmpty()){ 
            this.prenotazioni.remove(chiave);
        }
        return true;
    }

    /** 
     * @copydoc IntGestorePrenotazioni::removePrenotazione
     */
    @Override
    public boolean removePrenotazione(Prenotazione prenotazione) {
        boolean flag =  this.rimuovi(prenotazione);
        if (!flag) return false;
        return this.salva();
    }
    
    /** 
     * @copydoc IntGestorePrenotazioni::removePrenotazioneESuccessive
     */
    @Override
    public boolean removePrenotazioneESuccessive(Prenotazione p) {
        int chiave = this.calcolaChiave(p);
        ArrayList<Prenotazione> al = this.prenotazioni.get(chiave);
        if (al == null) return false;

        Docente doc = p.getDocente();
        Aula a = p.getAula();
        TipoAttivita ta = p.getTipoAttivita();
        String na = p.getNomeAttivita();
        LocalTime inizio = p.getOraInizio();
        LocalTime fine = p.getOraFine();

        List<Prenotazione> rimosse = new ArrayList<>();
        LocalDate d = p.getData();
        while (true) {
            Prenotazione corrente = new Prenotazione(doc, a, ta, na, d, inizio, fine);
            if (!al.remove(corrente)) break;
            rimosse.add(corrente);
            d = d.plusDays(7);
        }

        
        if (rimosse.isEmpty()) return false;

        if (al.isEmpty()) {
            this.prenotazioni.remove(chiave);
        }

        if (!this.salva()) {
            for (Prenotazione r : rimosse) {
                this.inserisci(r);
            }
            return false;
        }
        return true;
    }
 

    /**   
     * @copydoc IntGestorePrenotazioni::removePrenotazioni(Docente)
     */
    @Override
    public boolean removePrenotazioni(Docente docente) {
        for (Prenotazione p: this.getPrenotazioniConDocente(docente)){
            this.removePrenotazione(p);
        }
        
        return this.salva();
    }

    /**
     * @copydoc IntGestorePrenotazioni::removePrenotazioni(Aula)
     */
    @Override
    public boolean removePrenotazioni(Aula aula) {
        
        for (Prenotazione p: this.getPrenotazioni()){
            if (p.getAula().equals(aula)){
                this.removePrenotazione(p);
            }
        }
        return this.salva();
    }

    /**
     * @copydoc IntGestorePrenotazioni::searchPrenotazione(Prenotazione)
     */
    @Override
    public boolean searchPrenotazione(Prenotazione prenotazione) {
        for(Prenotazione p: this.getPrenotazioni()){
            if(p.equals(prenotazione))
                return true;
        }
        return false;
    }

    /**    
     * @copydoc IntGestorePrenotazioni::searchPrenotazione(LocalDate, LocalTime, LocalTime)
     */
    @Override
    public List<Prenotazione> searchPrenotazione(LocalDate data,
                                             LocalTime oraInizio,
                                             LocalTime oraFine) {
    List<Prenotazione> al = new ArrayList<>();
    for (Prenotazione p : this.getPrenotazioni()) {
        boolean match = p.getData().equals(data) && (
                oraInizio.equals(oraFine)
                        ? !p.getOraInizio().isAfter(oraInizio) && p.getOraFine().isAfter(oraInizio)
                        : oraInizio.isBefore(p.getOraFine()) && p.getOraInizio().isBefore(oraFine)
        );
        if (match) {
            al.add(p);
        }
    }
    al.sort(new PrenotazioneComparator());
    return al;
}

    /** 
     * @copydoc IntGestorePrenotazioni::getPrenotazioni
     */
    @Override
    public List<Prenotazione> getPrenotazioni() {
        ArrayList <Prenotazione> al = new ArrayList<>();
        for (List<Prenotazione> lp: this.prenotazioni.values()){
            al.addAll(lp);
        }
        al.sort(new PrenotazioneComparator());
        return al;
    }

    /**  
     * @copydoc IntPrenotazioniAule::getAuleOccupate(LocalDate, LocalTime, LocalTime)
     */
    @Override
    public List<Aula> getAuleOccupate(LocalDate data, LocalTime oraInizio,
                                      LocalTime oraFine) {
        HashSet <Aula> al = new LinkedHashSet<>();
        for (Prenotazione p : this.searchPrenotazione(data, oraInizio, oraFine)){
            al.add(p.getAula());
        }
        List<Aula> alSorted = new LinkedList<Aula>(al);
        //alSorted.sort(new AulaComparator());
        return alSorted;

    }

    /**  
     * @copydoc IntGestorePrenotazioni::getPrenotazioniConDocente(Docente)
     */
    @Override
    public List<Prenotazione> getPrenotazioniConDocente(Docente docente) {
        ArrayList<Prenotazione> al = new ArrayList<>(); 
        for(Prenotazione p: this.getPrenotazioni()){
            if(p.getDocente().equals(docente))
                al.add(p);
        }
        al.sort(new PrenotazioneComparator());
        return al;
    }

    /**  
     * @copydoc IntGestorePrenotazioni::getPrenotazioniConAula(Aula)
     */
    @Override
    public List<Prenotazione> getPrenotazioniConAula(Aula aula){
        ArrayList<Prenotazione> al = new ArrayList<>(); 
        for(Prenotazione p: this.getPrenotazioni()){
            if(p.getAula().equals(aula))
                al.add(p);
        }
        al.sort(new PrenotazioneComparator());
        return al;
    }
    /** 
     * @copydoc IntGestorePrenotazioni::isRicorrente(Prenotazione)
     */
    @Override
    public boolean isRicorrente(Prenotazione p) {
        Docente doc= p.getDocente();
        Aula a=p.getAula();
        TipoAttivita ta= p.getTipoAttivita();
        String na=p.getNomeAttivita();
        LocalTime inizio = p.getOraInizio();
        LocalTime fine = p.getOraFine();
        ArrayList<Prenotazione> al = this.prenotazioni.get(this.calcolaChiave(p));
        
        if (al == null) return false;
        
        Prenotazione succ= new Prenotazione(doc,a,ta,na,p.getData().plusDays(7),inizio,fine);
        Prenotazione prec= new Prenotazione(doc,a,ta,na,p.getData().minusDays(7),inizio,fine);
        return al.contains(succ)||al.contains(prec);
        
    }

    /** 
     * @copydoc IntGestorePrenotazioni::inizioRicorrenza(Prenotazione)
     */
    @Override
    public LocalDate inizioRicorrenza(Prenotazione p) {
        LocalDate inizioRicorrenza =p.getData();
        
        Docente doc= p.getDocente();
        Aula a=p.getAula();
        TipoAttivita ta= p.getTipoAttivita();
        String na=p.getNomeAttivita();
        LocalTime inizio = p.getOraInizio();
        LocalTime fine = p.getOraFine();
        ArrayList<Prenotazione> al = this.prenotazioni.get(this.calcolaChiave(p));
        
        if (al == null) return inizioRicorrenza;
        
        Prenotazione succ= new Prenotazione(doc,a,ta,na,p.getData().minusDays(7),inizio,fine);
        while (al.contains(succ)){
            inizioRicorrenza=inizioRicorrenza.minusDays(7);
            succ.setData(inizioRicorrenza.minusDays(7));
            
        }
        
        return inizioRicorrenza;
    }

    /** 
     * @copydoc IntGestorePrenotazioni::fineRicorrenza(Prenotazione)
     */
    @Override
    public LocalDate fineRicorrenza(Prenotazione p) {
        LocalDate fineRicorrenza =p.getData();
        
        Docente doc= p.getDocente();
        Aula a=p.getAula();
        TipoAttivita ta= p.getTipoAttivita();
        String na=p.getNomeAttivita();
        LocalTime inizio = p.getOraInizio();
        LocalTime fine = p.getOraFine();
        ArrayList<Prenotazione> al = this.prenotazioni.get(this.calcolaChiave(p));
        
        if (al == null) return fineRicorrenza;
        
        Prenotazione succ= new Prenotazione(doc,a,ta,na,p.getData().plusDays(7),inizio,fine);
        while (al.contains(succ)){
            fineRicorrenza=fineRicorrenza.plusDays(7);
            succ.setData(fineRicorrenza.plusDays(7));
            
        }
        
        return fineRicorrenza;
    }

    /**
     * @copydoc Caricabile::fromRow(String) 
     */
    @Override
    public boolean fromRow(String row) {
        if (row==null) return false;
        String campi[]= row.split(";");
        Docente d=this.risolutoreDocenti.getDocentiConEmail(campi[0]);
        if (d==null) return false;
        Aula a=this.risolutoreAule.getAulaConCodice(campi[1]);
        if (a==null) return false;
        
        Prenotazione p = new Prenotazione(d,a,TipoAttivita.valueOf(campi[2]),campi[3],LocalDate.parse(campi[4]),LocalTime.parse(campi[5]), LocalTime.parse(campi[6]));
        if (!this.isAccettabile(p)) return false;

        this.inserisci(p);
        return true;
    }
}
