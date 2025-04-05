package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;

public interface IDrawForme extends IVisitor {
    void draw(Cercle c);
    void draw(Carre c);
}