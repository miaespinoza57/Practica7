package com.example.herencia;

public class DispositivoElectronico {
    private String modelo;
    private String fabricante;
    private double consumoEnergia;
    private boolean encendido;

    public DispositivoElectronico(String modelo, String fabricante, double consumoEnergia,String unidadMedida, boolean encendido){
        this.modelo=modelo;
        this.fabricante=fabricante;
        this.consumoEnergia=consumoEnergia;
        this.encendido=encendido;
    }

    public void encender(){
        System.out.println("Esta encendido");
        encendido=true;
    }
    public void apagar(){
        System.out.println("Esta apagado");
        encendido=false;
    }
    public String obtenerEstado(){
       String informacion;
       if(encendido){
           informacion=("Esta encendido");
       }
       else{
           informacion=("Esta apagado");
       }
       return informacion;
    }
    @Override
    public String toString() {

        return "Modelo: " + modelo +
                ", Fabricante: " + fabricante +
                ", Consumo: " + consumoEnergia ;
    }

}