/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package gm.com.mx;

import gm.com.mx.domain.*;

/**
 *
 * @author carlo
 */
public class EnumEquipo {

    public static void main(String[] args) {
        Equipo equipo1 = Equipo.BARCELONA;
        Demarcacion demarcacion1 = Demarcacion.DELANTERO;
        Futbolista f1 = new Futbolista("Lionel Messi",10,equipo1,demarcacion1);
        System.out.println(f1);
    }
}
