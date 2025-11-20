// ComponentA

package com.example.solid;

public class GPS {
    private Mediator mediator;

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    public void actualizarPosicion(){
        System.out.println("GPS: Posicion actualizada. Coordenadas estables");
        mediator.notify(this, "POSICION_ESTABLE");
        //Más lógica de ser necesaria...
    }
}
