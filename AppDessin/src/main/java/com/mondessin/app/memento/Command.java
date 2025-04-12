package com.mondessin.app.memento;

public interface Command {
    void execute(); 

    void undo(); 

    void redo(); 

    boolean isUndoable(); 

    boolean isRedoable(); 
    
}
