/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package mx.itson.terminalautobuses.enums;

/**
 *
 * @author dag13
 */
public enum Ciudad {
    NAVOJOA("Navojoa"),
    OBREGON("Obregón"),
    EMPALME("Empalme"),
    GUAYMAS("Guaymas"),
    HERMOSILLO("Hermosillo"),
    SANTA_ANA("Santa Ana"),
    MAGDALENA("Magdalena"),
    IMURIS("Imuris"),
    NOGALES("Nogales");
    
    final String etiqueta;

    //Constructor
    private Ciudad(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    //Para agregarlo al Combobox
    @Override
    public String toString() {
        return etiqueta;
    }
}