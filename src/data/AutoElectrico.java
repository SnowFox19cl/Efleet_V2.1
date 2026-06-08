/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

/**
 *
 * @author nacho
 */
public class AutoElectrico extends VehiculoElectrico{
    //atributos
    private int plazas;
    private String segmentos;
    
    //constructor
    public AutoElectrico(int plazas, String segmentos, String marca, int id, String modelo, double bateriaKWH, int autonomiaKm, String estado, double consumoEnergia, String tipoVehiculo) {
        super(marca, id, modelo, bateriaKWH, autonomiaKm, estado, consumoEnergia, tipoVehiculo);
        this.plazas = plazas;
        this.segmentos = segmentos;
    }
    //getter y setter
    public int getPlazas() {
        return plazas;
    }

    public void setPlazas(int plazas) {
        this.plazas = plazas;
    }

    public String getSegmentos() {
        return segmentos;
    }

    public void setSegmentos(String segmentos) {
        this.segmentos = segmentos;
    }
    
    //metodo
    public double consumoEnergia(double km) {
        return km * 0.15;
    }

    public String tipoVehiculo() {
        return "Auto Eléctrico";
    } 
}
