package com.example.solid;

public class Main {
    public static void main(String[] args) {
        // 1. Crear el sistema
        ControladorVuelo dron = new ControladorVuelo();

        System.out.println(".:ESCENARIO 1: Vuelo Normal:.");
        //GPS detecta a dron estable
        dron.getGPS().actualizarPosicion();
        //Mediador enciende la camara y ajusta el motor

        System.out.println("\n\n\n");

        System.out.println(".:ESCENARIO 2: Emergencia:.");
        //La bateria tiene poco nivel
        dron.getBateria().reportarNivelBajo();
        //El mediador apaga la camara y ordena aterrizar.
    }
}