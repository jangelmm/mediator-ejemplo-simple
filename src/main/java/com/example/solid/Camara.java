// ComponentC

package com.example.solid;

public class Camara {
    private Mediator mediator;

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    public void iniciarGrabacion(){
        System.out.println("CAMARA: Grabando video en 4k");
        mediator.notify(this, "GRABANDO");
    }

    public void apagar(){
        System.out.println("CAMARA: Apagada para ahorrar energia");
    }
}
