package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IDrawForme;

public abstract class AForme extends AObservable {

    protected IBehaviorForme behavior;

    public AForme(IBehaviorForme behavior) {
        this.behavior = behavior;
    }

    public abstract void accept(IDrawForme visitor);

    
}
