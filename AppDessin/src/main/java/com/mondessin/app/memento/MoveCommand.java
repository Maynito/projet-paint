package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.CompositeForme;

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
        forme.setX(newX);
        forme.setY(newY);
        if (forme instanceof CompositeForme) {
            System.out.println("CompositeForme detected, updating child positions.");
            for (AForme child : ((CompositeForme) forme).getFormes()) {
                int childX = child.getX() - forme.getX();
                int childY = child.getY() - forme.getY();
                child.setX(childX + newX);
                child.setY(childY + newY);
            }
            ((CompositeForme)forme).updateContour();
        }
    }

    @Override
    public void undo() {
        memento.restore(forme);
        if (forme instanceof CompositeForme) {
            for (AForme child : ((CompositeForme) forme).getFormes()) {
                int childX = child.getX() - forme.getX();
                int childY = child.getY() - forme.getY();
                child.setX(childX + memento.getX());
                child.setY(childY + memento.getY());
            }
            ((CompositeForme)forme).updateContour();
            
        }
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
