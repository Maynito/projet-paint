package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;

public class ResizeCommand implements Command{
    
    private AForme forme;
    private int newWidth, newHeight, newRayon;

    private int newX, newY;

    private int maxSize;

    private Memento memento;

    public ResizeCommand(AForme forme, int maxSize, Memento memento) {
        this.forme = forme;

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
