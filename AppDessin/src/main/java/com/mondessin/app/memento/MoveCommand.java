package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;

public class MoveCommand implements Command{

    private final AForme forme;
    private final Memento memento;
    private final int newX, newY;

    public MoveCommand(AForme forme, int newX, int newY, Memento memento) {
        this.forme = forme;
        this.memento = memento;
        this.newX = newX;
        this.newY = newY;
    }

    @Override
    public void execute() {
        System.err.println("MoveCommand.execute() called");
        forme.setX(newX);
        forme.setY(newY);
    }

    @Override
    public void undo() {
        memento.restore(forme);
    }

    @Override
    public void redo() {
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
