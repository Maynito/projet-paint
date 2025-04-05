package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;

public interface IVisitor {
    void visiter(Cercle c);
    void visiter(Carre c);
}