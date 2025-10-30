/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gm.com.mx.domain;

/**
 *
 * @author carlo
 */
public class Futbolista {
    private String nombre;
    private int dorsal;
    Equipo equipo;
    Demarcacion demarcacion;

    public Futbolista(String nombre, int dorsal, Equipo equipo, Demarcacion demarcacion) {
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.equipo = equipo;
        this.demarcacion = demarcacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public Demarcacion getDemarcacion() {
        return demarcacion;
    }

    public void setDemarcacion(Demarcacion demarcacion) {
        this.demarcacion = demarcacion;
    }

    @Override
    public String toString() {
        return "Futbolista{" + "nombre=" + nombre + ", dorsal=" + dorsal + ", equipo=" + equipo + ", demarcacion=" + demarcacion + '}';
    }
}
