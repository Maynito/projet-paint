package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;

public class Cercle extends AForme {

    private int rayon;

    public Cercle(int rayon, IBehaviorForme behavior) {
        super(behavior);
        this.rayon = rayon;
    }

}

