package org.cfs;

public class Car {
    private Engine engine;
    public Car(){
//        System.out.println("Car constructor called!");
    }
    public Car(Engine engine){
        System.out.println("Para Constructor Called");
        this.engine=engine;
        System.out.println("Inject: "+engine.getClass().getSimpleName());
    }
    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Injected: "+engine.getClass().getSimpleName());
    }

    public void drive(){
        int start = engine.start();
        if(start>=1){
            System.out.println("Let's Drive!");
        }else{
            System.out.println("Engine not found!");
        }
    }
}
