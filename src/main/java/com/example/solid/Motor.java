// ComponentB

package com.example.solid;

public class Motor {
    private Mediator mediator;

    public void setMediator(Mediator mediator){
        this.mediator = mediator;
    }

    public void ajustarPotencia(int nivel){
        System.out.println("MOTOR: Potencia ajustada al " + nivel + "%");
    }

    public void aterrizarEmergencia(){
        System.out.println("MOTOR: Iniciando secuencia de aterrizaje...");
    }
}
