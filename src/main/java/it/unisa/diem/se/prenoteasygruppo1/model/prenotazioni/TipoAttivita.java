/**
 * @file TipoAttivita.java
 * @brief Questo file contiene la definizione dell'enumerazione TipoAttivita.
 *
 * @details Rappresenta le diverse tipologie di attività didattiche o eventi
 * per le quali è possibile effettuare una prenotazione nel sistema PrenotEasy.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

/**
 * @brief Enumerazione che definisce le tipologie di attività prenotabili. 
 */
public enum TipoAttivita {
    LEZIONE,        ///< Rappresenta un'attività didattica frontale o lezione in aula.
    LABORATORIO,    ///< Rappresenta un'attività didattica pratica o di laboratorio.
    SEMINARIO,      ///< Rappresenta un seminario o incontro di approfondimento.
    ESAME,          ///< Rappresenta una sessione d'esame o prova di valutazione.
    CONFERENZA,     ///< Rappresenta una conferenza, convegno o evento accademico.
    ALTRO           ///< Rappresenta qualsiasi altra tipologia di attività non riconducibile alle precedenti.
}