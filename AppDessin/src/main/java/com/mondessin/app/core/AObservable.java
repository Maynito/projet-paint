package com.mondessin.app.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import com.mondessin.app.observer.IObserver;

public abstract class AObservable extends AClonable implements Serializable {

    private static final long serialVersionUID = 1L;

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
