/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gm.com.mx.domain;

/**
 *
 * @author carlo
 */
public enum Equipo {
    BARCELONA("FC Barcelona",1), REAL_MADRID("FC Real Madrid",2),
    SEVILLA("Sevilla FC",4), VILLAREAL("Villareal",7); 

    private String nombreClub;
    private int puestoLiga;

    private Equipo(String nombreClub, int puestoLiga) {
        this.nombreClub = nombreClub;
        this.puestoLiga = puestoLiga;
    }

    public String getNombreClub() {
        return nombreClub;
    }

    public void setNombreClub(String nombreClub) {
        this.nombreClub = nombreClub;
    }

    public int getPuestoLiga() {
        return puestoLiga;
    }

    public void setPuestoLiga(int puestoLiga) {
        this.puestoLiga = puestoLiga;
    }
    
    
}
