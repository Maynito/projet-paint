package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IVisitor;

import java.awt.Graphics;

public class UndoButton extends Abouton {

    public UndoButton(int longueur, int largeur, IBehaviorForme behavior) {
        super(longueur, largeur, "undo.png", behavior);
    }

    @Override
    public void accept(IVisitor visitor) {
        visitor.visiter(this);
    }

}