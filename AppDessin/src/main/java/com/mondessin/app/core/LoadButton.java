package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IVisitor;

public class LoadButton extends Abouton {

    public LoadButton(int longueur, int largeur, IBehaviorForme behavior) {
        super(longueur, largeur, "load,png", behavior);
    }

    @Override
    public void accept(IVisitor visitor) {
        visitor.visiter(this);
    }

}