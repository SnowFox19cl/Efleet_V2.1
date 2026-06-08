/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

/**
 *
 * @author matia
 */
public class BicicletaElectrica extends VehiculoElectrico {
    private String tipoMarco;
    private boolean asistenciaPedaleo;
    private double pesoKg;

    public BicicletaElectrica(String marca, int id, String modelo,
                              double bateriaKWh, int autonomiaKm,
                              String estado, double consumoEnergia,
                              String tipoVehiculo,
                              String tipoMarco, boolean asistenciaPedaleo, double pesoKg) {
        super(marca, id, modelo, bateriaKWh, autonomiaKm, estado, consumoEnergia, tipoVehiculo);
        this.tipoMarco = tipoMarco;
        this.asistenciaPedaleo = asistenciaPedaleo;
        this.pesoKg = pesoKg;
    }

    public String getTipoMarco() {
        return tipoMarco;
    }

    public void setTipoMarco(String tipoMarco) {
        this.tipoMarco = tipoMarco;
    }

    public boolean isAsistenciaPedaleo() {
        return asistenciaPedaleo;
    }

    public void setAsistenciaPedaleo(boolean asistenciaPedaleo) {
        this.asistenciaPedaleo = asistenciaPedaleo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    
    public double consumoEnergia(double km) {
        return km * 0.08;
    }

 
    public String tipoVehiculo() {
        return "Bicicleta Eléctrica";
    }
}