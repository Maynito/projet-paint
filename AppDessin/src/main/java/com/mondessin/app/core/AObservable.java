package com.mondessin.app.core;

import java.util.ArrayList;
import java.util.List;
import com.mondessin.app.observer.IObserver;
import java.awt.Canvas;

public abstract class AObservable extends AClonable {

    private List<IObserver> observers = new ArrayList<>();

    public void addObserver(IObserver obs) {
        observers.add(obs);
    }
    
    public void notifyObservers(AForme forme) {
        for (IObserver obs : observers) {
            obs.update(forme);
        }
    }

    public void removeObserver(IObserver obs) {
        observers.remove(obs);
    }
}
