package com.core.concepts;
public class car {
    engine engine;
    
    public engine getEngine() {
        return engine;
    }

    public void setEngine(engine engine) {
        this.engine = engine;
    }

    public void start(){
        engine.startEngine();
        System.out.println("car started  ");

    }

}
