/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.terminalautobuses.entidades;

/**
 *
 * @author dag13
 */
public class Asiento {
    
    //Atributos
    private String numero;
    private Pasajero pasajero;

    //Constructores
    public Asiento() {}

    public Asiento(String numero, Pasajero pasajero) {
        this.numero = numero;
        this.pasajero = pasajero;
    }

    //Getters & Setters
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public Pasajero getPasajero() {
        return pasajero;
    }
    public void setPasajero(Pasajero pasajero) {
        this.pasajero = pasajero;
    }
}