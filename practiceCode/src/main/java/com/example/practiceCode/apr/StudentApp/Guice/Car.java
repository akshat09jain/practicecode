package com.example.practiceCode.apr.StudentApp.Guice;

import javax.inject.Inject;

public class Car {
    private final Engine engine;

    @Inject
    public Car(Engine engine){
        this.engine=engine;
    }
    public void drive() {
        System.out.println("Car is driving...");
        engine.start();
    }
}
