/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

/**
 *
 * @author nacho
 */
public class ScooterElectrico extends VehiculoElectrico{
   
    //atributos
    private int potenciaW;
    private boolean plegable;
    
    //constructor
    public ScooterElectrico(int potenciaW, boolean plegable, String marca, int id, String modelo, double bateriaKWH, int autonomiaKm, String estado, double consumoEnergia, String tipoVehiculo) {
        super(marca, id, modelo, bateriaKWH, autonomiaKm, estado, consumoEnergia, tipoVehiculo);
        this.potenciaW = potenciaW;
        this.plegable = plegable;
    }
    
    //getter y setter

    public int getPotenciaW() {
        return potenciaW;
    }

    public void setPotenciaW(int potenciaW) {
        this.potenciaW = potenciaW;
    }

    public boolean isPlegable() {
        return plegable;
    }

    public void setPlegable(boolean plegable) {
        this.plegable = plegable;
    }
    
    //metodo
   public void plegarScooter() {
        if (plegable) {
            System.out.println("El scooter ha sido plegado para transporte.");
        } else {
            System.out.println("Este modelo no es plegable.");
        }
    }

    public void mostrarPotencia() {
        System.out.println("Potencia del scooter: " + potenciaW + "W");
    }

        
    }
