package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IDrawForme;
import com.mondessin.app.visitor.IVisitor;

public abstract class AForme extends AObservable {

    protected IBehaviorForme behavior;

    public AForme(IBehaviorForme behavior) {
        this.behavior = behavior;
    }

    public abstract void accept(IVisitor visitor);

    
}
