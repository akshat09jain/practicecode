package com.example.practiceCode.apr.StudentApp.Guice;

import com.google.inject.AbstractModule;

public class AppModule extends AbstractModule {
    @Override
    public void configure(){
        bind(Engine.class).to(DieselEngine.class);
    }
}
