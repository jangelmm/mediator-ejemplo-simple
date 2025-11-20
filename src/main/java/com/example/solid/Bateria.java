// ComponentD

package com.example.solid;

public class Bateria {
    private Mediator mediator;

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    public void reportarNivelBajo(){
        System.out.println("BATERIA: !Nivel critico (15%)!");
        mediator.notify(this, "BATERIA_BAJA");
    }
}
