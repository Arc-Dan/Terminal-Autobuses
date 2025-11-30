/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.entidades;

import java.util.List;

/**
 *
 * @author dag13
 */
public class Autobus {
    
    //Atributos
    private int id;
    private String nombre;
    private Terminal terminal;
    private List<Asiento> asientos;

    //Constructores
    public Autobus() {}

    public Autobus(int id, String nombre, Terminal terminal, List<Asiento> asientos) {
        this.id = id;
        this.nombre = nombre;
        this.terminal = terminal;
        this.asientos = asientos;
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
    public Terminal getTerminal() {
        return terminal;
    }
    public void setTerminal(Terminal terminal) {
        this.terminal = terminal;
    }
    public List<Asiento> getAsientos() {
        return asientos;
    }
    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos;
    }
}