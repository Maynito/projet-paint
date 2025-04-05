package com.mondessin.app.core;

import java.util.ArrayList;
import java.util.List;
import com.mondessin.app.observer.IObserver;

public abstract class AObservable extends AClonable {

    private List<IObserver> observers = new ArrayList<>();

    public void addObserver(IObserver obs) {
        observers.add(obs);
    }
    
    public void notifyObservers() {
        for (IObserver obs : observers) {
            obs.update();
        }
    }
}
