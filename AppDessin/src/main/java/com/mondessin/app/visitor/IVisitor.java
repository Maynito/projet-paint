package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.LoadButton;
import com.mondessin.app.core.RedoButton;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.TrashButton;
import com.mondessin.app.core.UndoButton;
import com.mondessin.app.core.CompositeForme;

import java.awt.Composite;

import com.mondessin.app.core.Abouton;

public interface IVisitor {
    void visiter(Cercle c);
    void visiter(Carre c);
    void visiter(CompositeForme cf);
    void visiter(SaveButton s);
    void visiter(LoadButton l);
    void visiter(TrashButton t);
    void visiter(UndoButton u);
    void visiter(RedoButton r);
}