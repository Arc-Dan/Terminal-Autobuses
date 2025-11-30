/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.entidades;

/**
 *
 * @author dag13
 */
public class Boleto {
    
    //Atributos
    private int id;
    private Pasajero pasajero;
    private Autobus autobus;
    private double precio;
    private String fechaCompra;

    //Constructores
    public Boleto() {}

    public Boleto(int id, Pasajero pasajero, Autobus autobus, double precio, String fechaCompra) {
        this.id = id;
        this.pasajero = pasajero;
        this.autobus = autobus;
        this.precio = precio;
        this.fechaCompra = fechaCompra;
    }
    
    //Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Pasajero getPasajero() {
        return pasajero;
    }
    public void setPasajero(Pasajero pasajero) {
        this.pasajero = pasajero;
    }
    public Autobus getAutobus() {
        return autobus;
    }
    public void setAutobus(Autobus autobus) {
        this.autobus = autobus;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getFechaCompra() {
        return fechaCompra;
    }
    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }
}