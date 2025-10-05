package com.example.herencia;

import java.util.Random;

public class SensorAceleracion extends Sensor {
    private double valorEjeX;
    private double valorEjeY;
    private double valorEjeZ;

    SensorAceleracion(String modelo, String fabricante, double consumoEnergia,String unidadMedida, boolean encendido){
        super(modelo, fabricante, consumoEnergia, unidadMedida,encendido);
    }

    double leerValor(){
        Random rmd = new Random();
        valorEjeX = rmd.nextDouble() * 10;
        valorEjeY = rmd.nextDouble() * 10;
        valorEjeZ = rmd.nextDouble() * 10;
        System.out.println("Valoro del eje x"+valorEjeX);
        System.out.println("Valoro del eje y"+valorEjeY);
        System.out.println("Valoro del eje z"+valorEjeZ);
        return Math.sqrt((valorEjeX*valorEjeX)+(valorEjeZ*valorEjeZ)+(valorEjeY*valorEjeY));
    }

}
