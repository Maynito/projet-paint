package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;

import java.awt.*;

public class AWT implements IDrawForme {

    private Graphics g;

    @Override
    public void draw(Cercle c) {
        System.out.println("Drawing a circle using AWT");
    }

    @Override
    public void draw(Carre c) {
        System.out.println("Drawing a square using AWT");
        if (g != null) {
            int x = c.getX();
            int y = c.getY();
            int longueur = c.getLongueur();
            int largeur = c.getLargeur();
            String color = c.getColor();
            g.drawRect(x, y, longueur, largeur);
            g.setColor(Color.decode(color));
        }
    }

    @Override
    public void visiter(Cercle c) {
        draw(c);
    }

    @Override
    public void visiter(Carre c) {
        draw(c);
    }

    public void setGraphics(Graphics g) {
        this.g = g;
    }
}