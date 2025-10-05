package com.example.herencia;

import java.util.Random;

public class SensorPresion extends Sensor{
    private double valorActual;
    SensorPresion(String modelo, String fabricante, double consumoEnergia,String unidadMedida, boolean encendido){
        super(modelo, fabricante, consumoEnergia, unidadMedida,encendido);
    }
    double leerValor(){
        System.out.println("Leyendo Sensor");
        Random rmd=new Random();
        valorActual=rmd.nextInt(1100)+900;
        return valorActual;
    }
}
