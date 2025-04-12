package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;

public class ChangeSize implements Command {
    private final AForme forme;
    private final int newWidth, newHeight;
    private final int newRayon;
    private final Memento memento;

    public ChangeSize(AForme forme, int newWidth, int newHeight, int newRayon, Memento memento) {
        this.forme = forme;
        this.newWidth = newWidth;
        this.newHeight = newHeight;
        this.newRayon = newRayon;
        this.memento = memento;
    }

    @Override
    public void execute() {
        forme.setLargeur(newHeight);
        forme.setLongueur(newWidth);
        forme.setRayon(newRayon);
    }

    @Override
    public void undo() {
        memento.restore(forme);
    }

    @Override
    public void redo() {
        execute();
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
