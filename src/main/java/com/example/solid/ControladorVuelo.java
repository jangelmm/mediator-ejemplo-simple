package com.example.solid;

public class ControladorVuelo implements Mediator{
    // Composicion fuerte - los componentes son parte del controlador
    private final GPS gps;
    private final Motor motor;
    private final Camara camara;
    private final Bateria bateria;

    public ControladorVuelo(){
        this.gps = new GPS();
        this.motor = new Motor();
        this.camara = new Camara();
        this.bateria = new Bateria();

        //Inyeccion del mediator en los componentes
        this.gps.setMediator(this);
        this.motor.setMediator(this);
        this.camara.setMediator(this);
        this.bateria.setMediator(this);
    }

    //Getters para que el cliente pueda acceder a los componentes y simular acciones
    public GPS getGPS(){ return gps; }
    public Motor getMotor(){ return motor; }
    public Camara getCamara(){ return camara; }
    public Bateria getBateria(){ return bateria; }

    @Override
    public void notify(Object sender, String event){
        //Logica de coordinacion
        if(sender == bateria && "BATERIA_BAJA".equals(event)){
            reactOnBateriaBaja();
        }
        else if (sender == gps && "POSICION_ESTABLE".equals(event)){
            reactOnPosicionEstable();
        }
    }

    private void reactOnBateriaBaja(){
        System.out.println("MEDIADOR: Reaccionando a bateria baja -> Apagando sistemas no esenciales");
        camara.apagar(); // Apaga la camara
        motor.aterrizarEmergencia();
    }

    private void reactOnPosicionEstable(){
        System.out.println("MEDIADOR: Reaccionando a posicion estable -> Iniciando mision");
        camara.iniciarGrabacion();
        motor.ajustarPotencia(50);
    }
}
