/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

/**
 *
 * @author Antonio
 */
import java.util.List;

public interface IntGestoreDocenti extends RisolutoreDocenti {

    // adder
    boolean addDocente(Docente docente);

    // modificare (l'email non è modificabile)
    boolean modificaDocente(Docente docenteVecchio,String nuovoNome, String nuovoCognome);

    // remover
    boolean removeDocente(Docente docente);

    // getter
    List<Docente> getDocentiConNome(String nome);
    List<Docente> getDocentiConCognome(String cognome);
    List<Docente> getDocenti();
}
