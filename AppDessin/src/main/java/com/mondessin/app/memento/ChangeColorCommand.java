package com.mondessin.app.memento;

import com.mondessin.app.core.AForme;

public class ChangeColorCommand implements Command {

    private final AForme forme;
    private final String newColor, oldColor;

    public ChangeColorCommand(AForme forme, String color) {
        this.forme = forme;
        this.oldColor = forme.getBehavior().getColor();
        this.newColor = color;
    }

    @Override
    public void execute() {
        forme.getBehavior().setColor(newColor);
    }

    @Override
    public void undo() {
        forme.getBehavior().setColor(oldColor);
    }

    @Override
    public void redo() {
        forme.getBehavior().setColor(newColor);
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
