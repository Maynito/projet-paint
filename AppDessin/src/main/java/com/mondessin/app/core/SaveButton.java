package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IVisitor;

import java.awt.Graphics;

public class SaveButton extends Abouton {

    public SaveButton(int longueur, int largeur, IBehaviorForme behavior) {
        super(longueur, largeur, "save.png", behavior);
    }

    @Override
    public void accept(IVisitor visitor) {
        visitor.visiter(this);
    }


}