/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge;

import es.izquierdofp.heroforge.datos.DatabaseManager;

/**
 *
 * @author victo
 */
public class Main {
    public static void main(String[] args) {
        DatabaseManager.inicializar();
        System.out.println("Prueba: Base de datos lista");
    }
    
}
