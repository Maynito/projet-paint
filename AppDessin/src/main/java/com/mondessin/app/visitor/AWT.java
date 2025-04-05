package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;

public class AWT implements IDrawForme {
    @Override
    public void draw(Cercle c) {
        System.out.println("Drawing a circle using AWT");
    }

    @Override
    public void draw(Carre c) {
        System.out.println("Drawing a square using AWT");
    }

    @Override
    public void visiter(Cercle c) {
        draw(c);
    }

    @Override
    public void visiter(Carre c) {
        draw(c);
    }
}