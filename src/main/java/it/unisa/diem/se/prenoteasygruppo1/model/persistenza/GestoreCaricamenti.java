/**
 * @file GestoreCaricamenti.java
 * @brief Questo file contiene l'implementazione della classe GestoreCaricamenti
 * 
 * GestoreCaricamenti è una Classe Utility: Fornisce il metodo statico 
 * carica(nomeFile: String, destinazione: Caricabile): boolean per la lettura 
 * sequenziale da file locale.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


    /**
     * @brief La classe che si occupa di gestire tutte le operazioni di recupero dati da file
     * 
     * Questa classe è l'unico punto di interazione con il file System quando bisogna leggere
     * da un file.
     */
public class GestoreCaricamenti {

    /**
     * @brief Carica i dati da un file di testo e popola la destinazione specificata.
     *
     * Legge il file specificato riga per riga. Se il file non esiste o risulta vuoto,
     * l'operazione è considerata valida e restituisce @c true. Se il file contiene dati,
     * viene saltata la prima riga (intestazione CSV) e viene invocato il metodo 
     * @ref Caricabile::fromRow "fromRow()" per ciascuna riga successiva.
     * In caso di errori durante l'elaborazione di una singola riga, il processo di lettura 
     * prosegue con le righe rimanenti, ma il risultato complessivo segnerà l'esito come non valido.
     * 
     * @param[in] nomeFile Il percorso o il nome del file da leggere.
     * @param[in] destinazione L'oggetto gestore (che implementa l'interfaccia @ref Caricabile) 
     *                             destinato a ricevere i dati estratti dal file.
     * 
     * @pre @p nomeFile non deve essere @c null né una stringa vuota.
     * @pre @p destinazione non deve essere @c null.
     * @pre Per il caricamento delle prenotazioni, i dati di docenti ed aule devono essere già stati caricati in memoria.
     * @pre Deve essere invocato il metodo setRisolutori(RisolutoreAule aule, RisolutoreDocenti docenti) della classe GestorePrenotazioni 
     *      prima di eseguire il caricamento dei dati da file. 
     * 
     * @post Se restituisce @c true, lo stato di @p destinazione è stato popolato correttamente con tutti i dati del file (o invariato se il file è vuoto/inesistente).
     * @post Se restituisce @c false, si sono verificati errori di I/O o di parsing; @p destinazione potrebbe contenere un caricamento parziale che richiede l'arresto del programma.
     * @post Il file specificato da @p nomeFile non viene in alcun modo modificato o alterato.
     * 
     * @return @c true Se il file non esiste, è vuoto, oppure se tutte le righe sono state caricate ed elaborate correttamente.
     *         @c false Se il file non è leggibile (es. errori di I/O) oppure se almeno una riga è stata scartata o non è risultata valida.
     *
     * @warning Se il metodo restituisce @c false, l'esecuzione del programma deve essere bloccata, 
     *          al fine di evitare che una successiva operazione di salvataggio possa sovrascrivere 
     *          il file con dati parziali o incompleti.
     *
     * @note Ordine di caricamento vincolato all'avvio dell'applicazione:
     *       -# Docenti (@c GestoreDocenti)
     *       -# Aule (@c GestoreAule)
     *       -# Prenotazioni (@c ElencoPrenotazioni)
     *
     * @see Caricabile
     * @see Caricabile::fromRow(String)
     */
    public static boolean carica(String nomeFile, Caricabile destinazione) {
        if (nomeFile == null || nomeFile.trim().isEmpty() || destinazione == null) {
            return false;
        }

        //se il file non esiste, non faccio niente e non notifico erorri
        File file = new File(nomeFile);
        if (!file.exists()) {
            return true;
        }

        //se il file è una cartella, non faccio niente e notifico un errore
        if (file.isDirectory() || !file.canRead()) {
            return false;
        }

        boolean ok = true;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String intestazione = br.readLine();
            
            //se intestazione è null il file è vuoto, quindi non carico niente
            if (intestazione == null) {
                return true;
            }

            String riga;
            while ((riga = br.readLine()) != null) {
                //il catch serve se in future implementazioni decideremo di far lanciare a fromRow una RuntimeException
                try {
                    if (!destinazione.fromRow(riga)) {
                        ok = false;
                    }
                } catch (RuntimeException ex) { 
                    ok = false;
                }
            }
        }catch (IOException ex) {
            return false;
        }

        return ok;
    }
}