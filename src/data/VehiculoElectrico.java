/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

/**
 *
 * @author nacho
 */
//alexander medina y matias rios
public class VehiculoElectrico {
    //atributos
    private String marca;
    private int id;
    private String modelo;
    private double bateriaKWH;
    private int autonomiaKm;
    private String estado;
    private double consumoEnergia;
    private String tipoVehiculo;
    
    //constructor
    public VehiculoElectrico() {
    }
    public VehiculoElectrico(String marca, int id, String modelo, double bateriaKWH, int autonomiaKm, String estado, double consumoEnergia, String tipoVehiculo) {
        this.marca = marca;
        this.id = id;
        this.modelo = modelo;
        this.bateriaKWH = bateriaKWH;
        this.autonomiaKm = autonomiaKm;
        this.estado = estado;
        this.consumoEnergia = consumoEnergia;
        this.tipoVehiculo = tipoVehiculo;
    }
    
    //getter y setter

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getBateriaKWH() {
        return bateriaKWH;
    }

    public void setBateriaKWH(double bateriaKWH) {
        this.bateriaKWH = bateriaKWH;
    }

    public int getAutonomiaKm() {
        return autonomiaKm;
    }

    public void setAutonomiaKm(int autonomiaKm) {
        this.autonomiaKm = autonomiaKm;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getConsumoEnergia() {
        return consumoEnergia;
    }

    public void setConsumoEnergia(double consumoEnergia) {
        this.consumoEnergia = consumoEnergia;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }
    
    //metodos
    public void asignarviaje(double KmPrevistos) {
        if (!estado.equalsIgnoreCase("Disponible")) {
            System.out.println("No se puede asignar viaje. Estado actual: " + estado);
            return;
        }
        estado = "En uso";
        System.out.println("Viaje asignado por " + KmPrevistos + " km.");
    }

    public void finalizarviaje(double KmReales) {
        double consumo = KmReales * consumoEnergia; // consumo según factor
        bateriaKWH -= consumo;
        autonomiaKm -= KmReales;

        if (bateriaKWH <= 1 || autonomiaKm <= 0) {
            estado = "En carga";
        } else {
            estado = "Disponible";
        }

        System.out.println("Viaje finalizado. Consumo: " + consumo + " kWh.");
    }

    public void enviarmantenimiento() {
        estado = "Mantenimiento";
        System.out.println("Vehículo enviado a mantenimiento.");
        System.out.println("Vehículo enviado a mantenimiento.");
    }

    public void iniciarcarga() {
        estado = "Cargando";
        System.out.println("Carga iniciada.");
    }

    public void finalizarcarga() {
        bateriaKWH = 100;   // se asume carga completa
        autonomiaKm = 100;  // se asume autonomía completa
        estado = "Disponible";
        System.out.println("Carga finalizada. Vehículo disponible.");
    }

}
