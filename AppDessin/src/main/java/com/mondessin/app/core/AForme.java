package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;

public abstract class AForme extends AObservable {

    protected IBehaviorForme behavior;

    public AForme(IBehaviorForme behavior) {
        this.behavior = behavior;
    }

    
}
