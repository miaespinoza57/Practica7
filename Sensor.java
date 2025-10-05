package com.example.herencia;

abstract class Sensor extends DispositivoElectronico{
    String unidadMedida;
    boolean estaCalibrado;

     Sensor(String modelo, String fabricante, double consumoEnergia,String unidadMedida, boolean encendido){
         super(modelo, fabricante, consumoEnergia, unidadMedida,encendido);
        this.unidadMedida= unidadMedida;
        this.estaCalibrado=estaCalibrado;
    }

    public void calibrar(){
        System.out.println("Esta Calibrado");
        estaCalibrado=true;
    }
    abstract double leerValor();
    @Override
    public String toString() {
        return super.toString() + unidadMedida;
    }

}
