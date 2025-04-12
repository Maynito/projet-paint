package com.mondessin.app.memento;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import com.mondessin.app.core.AForme;

public class MementoComposite {

    private Memento parent;
    private Map<AForme, Memento> childs;

    public MementoComposite(Memento parent, List<AForme> children) {
        this.parent = parent;
        this.childs = new HashMap<>();
        for (AForme child : children) {
            childs.put(child, child.saveToMemento());
            System.err.println("pos avant: " + child.getX() + " " + child.getY());   
        }
    }

    public void restore(AForme forme) {
        parent.restore(forme);
        for (Map.Entry<AForme, Memento> entry : childs.entrySet()) {
            AForme child = entry.getKey();
            Memento memento = entry.getValue();
            memento.restore(child);
            System.err.println("pos apres: " + child.getX() + " " + child.getY());
        }
    }
}
