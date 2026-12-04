/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;

/**
 *
 * @author Antonio
 */
public interface Scrivibile {
    String getIntestazione();
    String toRow();
}
