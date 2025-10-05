package com.example.herencia;

import java.util.ArrayList;

public class SistemaMonitoreo {

        public static void main(String[] args) {
            ArrayList<Sensor> listaSensores = new ArrayList<>();

            // Instanciar 2 de cada tipo de sensor
            SensorTemperatura sTemp1 = new SensorTemperatura("T-100", "Siemens", 5.5, "°C", false);
            SensorTemperatura sTemp2 = new SensorTemperatura("T-200", "Honeywell", 4.8, "°C", true);

            SensorPresion sPres1 = new SensorPresion("P-300", "Bosch", 3.2, "Pa", false);
            SensorPresion sPres2 = new SensorPresion("P-400", "Bosch", 3.5, "Pa", true);

            SensorAceleracion sAcel1 = new SensorAceleracion("A-500", "Sony", 2.9, "m/s²", false);
            SensorAceleracion sAcel2 = new SensorAceleracion("A-600", "Sony", 3.1, "m/s²", true);

            listaSensores.add(sTemp1);
            listaSensores.add(sTemp2);
            listaSensores.add(sPres1);
            listaSensores.add(sPres2);
            listaSensores.add(sAcel1);
            listaSensores.add(sAcel2);
            for (Sensor s : listaSensores) {
                System.out.println("-----------------------------------");
                System.out.println(s); // mostrará modelo, fabricante y consumo
                s.encender();
                s.calibrar();
                double valor = s.leerValor();
                System.out.println("Valor leído: " + valor + " " + s.unidadMedida);
            }
        }


}
