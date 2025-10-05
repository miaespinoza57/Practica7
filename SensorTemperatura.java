package com.example.herencia;

import java.util.Random;

public class SensorTemperatura extends Sensor{
    private double valorActual;

    SensorTemperatura(String modelo, String fabricante, double consumoEnergia,String unidadMedida, boolean encendido){
        super(modelo, fabricante, consumoEnergia, unidadMedida,encendido);
    }
    double leerValor(){
        System.out.println("Leyendo Temperatura");
        Random rmd=new Random();
        valorActual=rmd.nextInt(35)+25;
        return valorActual;
    }
}
