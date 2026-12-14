/**
 * @file GestoreSalvataggi.java
 * @brief Questo file contiene l'implementazione della classe GestoreSalvataggi
 * 
 * GestoreSalvataggi è una Classe Utility: Fornisce il metodo statico
 * salva(nomeFile: String, elementi: `List<Scrivibile>`): boolean per la scrittura 
 * sequenziale su file locale.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/** @class GestoreSalvataggi
 *  @brief Classe concreta per la gestione dei salvataggi (di qualsiasi lista di oggetti scrivibili). 
 */
public class GestoreSalvataggi {

    /**
     * @brief Salva gli elementi specificati su un file di testo.
     *
     * @details Crea il file se non presente, altrimenti lo sovrascrive. Se la lista
     * @p elementi non è vuota, invoca @ref Scrivibile::getIntestazione() per scrivere
     * la prima riga (intestazione CSV) e @ref Scrivibile::toRow() su ogni elemento
     * per salvarne lo stato. Se si verifica una @c IOException durante l'apertura o la
     * scrittura del file, l'operazione viene interrotta e restituisce @c false.
     * 
     * @param[in] nomeFile Il percorso o il nome del file (esistente o da creare) su cui scrivere.
     * @param[in] elementi La lista degli elementi che implementano @ref Scrivibile da salvare.
     * 
     * @pre @p nomeFile non deve essere @c null né una stringa vuota.
     * @pre @p elementi non deve essere @c null.
     * 
     * @post Se restituisce @c true, il file di salvataggio è stato generato e popolato correttamente.
     * @post Se restituisce @c false, si sono verificati errori di I/O; il file potrebbe essere incompleto o non aggiornato.
     * @post Il file specificato da @p nomeFile viene creato o sovrascritto.
     * 
     * @return @c true se tutti gli elementi sono stati salvati correttamente,
     *         @c false se si sono verificati errori di I/O o di scrittura.
     *
     * @warning Se il metodo restituisce @c false la scrittura del file potrebbe essere
     *          incompleta. Per evitare perdita di dati al riavvio del sistema, è necessario
     *          ripetere il salvataggio.
     *
     * @see Scrivibile
     * @see Scrivibile::getIntestazione()
     * @see Scrivibile::toRow()
     */
    public static boolean salva(String nomeFile, List<? extends Scrivibile> elementi) {
        try ( PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomeFile)))){
            if (!elementi.isEmpty()){
                pw.println(elementi.get(0).getIntestazione());
                
                for (Scrivibile s: elementi){
                    pw.println(s.toRow());
                }
                
            }
        } catch (IOException ex) {
            return false;
        }
        return true;
    }
}