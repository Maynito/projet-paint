package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.core.Carre;

public class ResizeCommand implements Command{
    
    private AForme forme;
    private int oldWidth, oldHeight, oldRayon;
    private int newWidth, newHeight, newRayon;

    private int oldX, oldY;
    private int newX, newY;

    private int maxSize;

    private Memento memento;

    public ResizeCommand(AForme forme, int maxSize, Memento memento) {
        this.forme = forme;
        this.oldWidth = forme.getLargeur();
        this.oldHeight = forme.getLongueur();
        this.oldRayon = forme.getRayon();

        this.oldX = forme.getX();
        this.oldY = forme.getY();

        this.maxSize = maxSize;

        this.memento = memento;
    }

    @Override
    public void execute() {
        forme.resizeToFit(maxSize);

        newWidth = forme.getLargeur();
        newHeight = forme.getLongueur();
        newRayon = forme.getRayon();

        newX = forme.getX();
        newY = forme.getY();
        
    }
    
    @Override
    public void undo() {
        memento.restore(forme);
    }

    @Override
    public void redo() {
        forme.setLargeur(newWidth);
        forme.setLongueur(newHeight);
        forme.setRayon(newRayon);
        forme.setX(newX);
        forme.setY(newY);
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public boolean isRedoable() {
        return true;
    }
}
