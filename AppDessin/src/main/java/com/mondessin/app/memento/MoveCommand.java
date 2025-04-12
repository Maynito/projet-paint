package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.CompositeForme;

public class MoveCommand implements Command{

    private final AForme forme;
    private final Memento memento;
    private final int newX, newY;

    private int oldX, oldY;

    private MementoComposite mementoComposite;

    public MoveCommand(AForme forme, int newX, int newY, Memento memento, MementoComposite mementoComposite) {
        this.forme = forme;
        this.memento = memento;
        this.newX = newX;
        this.newY = newY;
        this.mementoComposite = mementoComposite;
    }

    @Override
    public void execute() {
        oldX = forme.getX(); 
        oldY = forme.getY();
    
        forme.setX(newX);
        forme.setY(newY);

        System.err.println("x: " + forme.getX() + " y: " + forme.getY());
    
        if (forme instanceof CompositeForme) {
            CompositeForme composite = (CompositeForme) forme;
    
            for (AForme child : composite.getFormes()) {
                int relativeX = child.getX() - oldX;
                int relativeY = child.getY() - oldY;
    
                child.setX(newX + relativeX);
                child.setY(newY + relativeY);
            }
    
            composite.updateContour();
        }
    }

    @Override
    public void undo() {
        if (mementoComposite != null) {
            mementoComposite.restore(forme);
        } else {
            memento.restore(forme);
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
