/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.heroforge.modelo;

/**
 *
 * @author victo
 */
public class Personaje {
    private int id;
    private String nombre;
    private int claseId;
    private int nivel;
    private int fuerza;
    private int agilidad;
    private int inteligencia;
    private String avatar;

    public Personaje() {
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getClaseId() {
        return claseId;
    }

    public int getNivel() {
        return nivel;
    }

    public int getFuerza() {
        return fuerza;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setClaseId(int claseId) {
        this.claseId = claseId;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public void setAgilidad(int agilidad) {
        this.agilidad = agilidad;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
    
    
    
}
