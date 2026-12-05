/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

/**
 *
 * @author Antonio
 */
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface IntGestoreAule extends RisolutoreAule {

    // getter
    List<Aula> getAule();
    List<Aula> getAuleConNome(String nome);
    List<Aula> getAuleConCapienzaMinima(int capienza);
    List<Aula> getAuleIn(String edificio);
    List<Aula> getAuleIn(String edificio, int piano);

    /**
     * Calcolata come getAule() meno le aule restituite da
     * IntPrenotazioniAule.getAuleOccupate.
     */
    List<Aula> getAuleDisponibili(LocalDate data, LocalTime oraInizio,
                                  LocalTime oraFine);

    List<Edificio> getEdifici();

    // adder
    boolean addAula(Aula aula);

    /**
     * Modifica (il codice non è modificabile).
     * L'aula è identificata dal codice, che non cambia mai.
     * Se cambiano edificio o piano, l'aula viene spostata nell'albero
     * (remove, set, add). Se il salvataggio fallisce, la modifica in
     * memoria viene annullata.
     */
    boolean modificaAula(Aula aula, String nuovoNome, String nuovoEdificio,
                         int nuovoPiano, int nuovaCapienza);

    // remover
    boolean removeAula(Aula aula);
}
