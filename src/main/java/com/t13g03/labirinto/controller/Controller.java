package com.t13g03.labirinto.controller;

public abstract class Controller<T>{
    private final T model;

    public Controller(T model){
        this.model = model;
    }
    public T getModel() {
        return model;
    }
}
