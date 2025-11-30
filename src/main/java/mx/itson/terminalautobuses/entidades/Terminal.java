/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.entidades;

import mx.itson.terminalautobuses.enums.Ciudad;

/**
 *
 * @author dag13
 */
public class Terminal {
    
    //Atributos
    private int id;
    private String nombre;
    private Ciudad ciudad;

    //Constructores
    public Terminal() {}

    public Terminal(int id, String nombre, Ciudad ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }
    
    public Terminal(Ciudad ciudad){
        this.ciudad = ciudad;
    }
    
    //Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Ciudad getCiudad() {
        return ciudad;
    }
    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }
}