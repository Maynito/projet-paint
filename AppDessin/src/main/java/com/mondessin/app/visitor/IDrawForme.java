package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.core.LoadButton;
import com.mondessin.app.core.RedoButton;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.TrashButton;
import com.mondessin.app.core.UndoButton;
import com.mondessin.app.core.CompositeForme;

public interface IDrawForme extends IVisitor {
    void draw(Cercle c);
    void draw(Carre c);
    void draw(CompositeForme cf);
    void draw(SaveButton s);
    void draw(LoadButton l);
    void draw(TrashButton t);
    void draw(UndoButton u);
    void draw(RedoButton r);
}