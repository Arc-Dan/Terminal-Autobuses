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
public class Pasajero {
    //Atributos
    private int id;
    private String nombre;
    private String asiento;
    private Ciudad origen;
    private Ciudad ciudad;
    private double monto;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pasajero{");
        sb.append("id=").append(id);
        sb.append(", nombre=").append(nombre);
        sb.append(", asiento=").append(asiento);
        sb.append(", origen=").append(monto);
        sb.append(", ciudad=").append(ciudad);
        sb.append(", monto=").append(monto);
        sb.append('}');
        return sb.toString();
    }

    //Constructores
    public Pasajero() {}

    public Pasajero(int id, String nombre, String asiento, Ciudad origen, Ciudad ciudad, double monto) {
        this.id = id;
        this.nombre = nombre;
        this.asiento = asiento;
        this.origen = origen;
        this.ciudad = ciudad;
        this.monto = monto;
    }
    
    public Pasajero(String nombre, String asiento, Ciudad origen, Ciudad ciudad, double monto) {
        this.nombre = nombre;
        this.asiento = asiento;
        this.origen = origen;
        this.ciudad = ciudad;
        this.monto = monto;
    }

    //Getters & Setters
    public Ciudad getTerminal() {
        return ciudad;
    }
    public void setTerminal(Ciudad ciudad) {
        this.ciudad = ciudad;
    }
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
    public String getAsiento() {
        return asiento;
    }
    public void setAsiento(String asiento) {
        this.asiento = asiento;
    }
    public double getMonto() {
        return monto;
    }
    public void setMonto(double monto) {
        this.monto = monto;
    }

    public Ciudad getOrigen() {
        return origen;
    }

    public void setOrigen(Ciudad origen) {
        this.origen = origen;
    }
}