package com.mondessin.app.core;

import java.io.Serializable;

import com.mondessin.app.behavior.IBehaviorForme;
import com.mondessin.app.visitor.IVisitor;
import com.mondessin.app.memento.Memento;


public abstract class AForme extends AObservable implements Serializable {

    private static final long serialVersionUID = 1L;

    protected IBehaviorForme behavior;
    protected int x, y;

    private int compositeX, compositeY;

    public AForme(IBehaviorForme behavior) {
        this.behavior = behavior;
        this.x = behavior.getX();
        this.y = behavior.getY();
    }

    public Memento saveToMemento() {
        return new Memento(x, y, getLongueur(), getLargeur(), behavior.getColor(), getRayon());
    }

    public abstract void accept(IVisitor visitor);

    public abstract boolean estDansZone(int x, int y);

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
        behavior.setX(x);
    }

    public void setY(int y) {
        this.y = y;
        behavior.setY(y);
    }

    public abstract int getLongueur();

    public abstract int getLargeur();

    public abstract int getRayon();

    public abstract void setLongueur(int longueur);

    public abstract void setLargeur(int largeur);

    public abstract void setRayon(int rayon);

    public abstract void resizeToFit(int maxSize);

    public abstract void restoreOriginalSize();

    public AForme clone() throws CloneNotSupportedException {
        AForme copy = (AForme) super.clone();
        copy.behavior = behavior.clone();
        return copy;
    }

    public IBehaviorForme getBehavior() {
        return behavior;
    }

    public void setBehavior(IBehaviorForme behavior) {
        this.behavior = behavior;
    }

    public int getCompositeX() {
        return compositeX;
    }

    public int getCompositeY() {
        return compositeY;
    }

    public void setCompositeX(int compositeX) {
        this.compositeX = compositeX;
    }

    public void setCompositeY(int compositeY) {
        this.compositeY = compositeY;
    }

}
