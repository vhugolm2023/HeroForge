/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge;

import es.izquierdofp.heroforge.datos.ClaseDAO;
import java.sql.*;
import es.izquierdofp.heroforge.datos.DatabaseManager;
import es.izquierdofp.heroforge.datos.PersonajeDAO;
import es.izquierdofp.heroforge.datos.RarezaDAO;

/**
 *
 * @author victo
 */
public class Main {

    public static void main(String[] args) throws SQLException {

        DatabaseManager.inicializar();
        PersonajeDAO pdao = new PersonajeDAO();
        ClaseDAO cdao = new ClaseDAO();
        RarezaDAO rdao = new RarezaDAO();
        System.out.println("Personajes: " + pdao.contar());
        System.out.println("Buscar jin: " + pdao.buscar("jin").size());
        System.out.println("Personaje 1: " + pdao.obtener(1).getNombre());
        System.out.println("Clases: " + cdao.contar());
        System.out.println("Rarezas: " + rdao.contar());

    }

}
