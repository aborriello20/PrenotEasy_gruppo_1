/**
 * @file GestoreSalvataggi.java
 * @brief Questo file contiene l'implementazione della classe GestoreSalvataggi
 * 
 * GestoreSalvataggi è una Classe Utility: Fornisce il metodo statico
 * salva(nomeFile: String, elementi: List<Scrivibile>): boolean per la scrittura 
 * sequenziale su file locale.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/** @class GestoreSalvataggi
 *  @brief Classe concreta per la gestione dei salvataggi (di qualsiasi lista di oggetti scrivibili). 
 */
public class GestoreSalvataggi {


    /**
     * @brief Salva gli elementi specificati su un file di testo.
     *
     * Crea il file se non presente, altrimenti lo sovrascrive.
     * viene invocato il metodo 
     * @ref Scrivibile::getIntestazione() per scrivere la prima riga (intestazione CSV) e viene invocato il metodo 
     * @ref Scrivibile::toRow "toRow()" su ogni elemento per salvarne lo stato.
     * In caso di errori durante la scrittura di una singola riga, il processo di scrittura 
     * prosegue con le righe rimanenti, ma il risultato complessivo segnerà l'esito come non valido.
     * 
     * @param[in] nomeFile Il percorso o il nome del file (esistente o da creare) su cui scrivere.
     * @param[in] elementi La lista degli elementi che implementano @ref Scrivibile da salvare.
     * 
     * @pre @p nomeFile non deve essere @c null né una stringa vuota.
     * @pre @p elementi non deve essere @c null.
     * 
     * @post Se restituisce @c true, il file di salvataggio è stato generato e popolato correttamente.
     * @post Se restituisce @c false, si sono verificati errori di I/O; il file potrebbe contenere un salvataggio parziale o corrotto.     
     * @post Il file specificato da @p nomeFile viene creato o sovrascritto.
     * 
     * @return @c true se tutti gli elementi sono stati salvati correttamente; 
     *         @c false se si sono verificati errori di I/O o di scrittura.
     *
     * @warning Se il metodo restituisce @c false la scrittura del file sarà parziale o corrotta. Per evitare problemi al momento del
     * riavvio del sistema, è necessario effettuare un nuovo salvataggio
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