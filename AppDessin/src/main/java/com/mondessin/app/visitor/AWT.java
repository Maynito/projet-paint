package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.LoadButton;
import com.mondessin.app.core.RedoButton;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.TrashButton;
import com.mondessin.app.core.UndoButton;

import java.awt.*;
import javax.swing.ImageIcon;

public class AWT implements IDrawForme {

    private Graphics g;

    @Override
    public void draw(Cercle c) {
        System.out.println("Drawing a circle using AWT");
        if (g != null) {
            int x = c.getX();
            int y = c.getY();
            int rayon = c.getRayon();
            String color = c.getColor();
    
            // Remplissage
            g.setColor(Color.decode(color));
            g.fillOval(x, y, rayon, rayon);
    
            // Contour noir
            g.setColor(Color.BLACK);
            g.drawOval(x, y, rayon, rayon);
        }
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

    
            // Remplissage
            g.setColor(Color.decode(color));
            g.fillRect(x, y, longueur, largeur);
    
            // Contour noir
            g.setColor(Color.BLACK);
            g.drawRect(x, y, longueur, largeur);
        }
    }

    @Override
    public void draw(SaveButton s) {
        System.out.println("Drawing a save button using AWT");
        
        if (s.getImageIcon() != null && g != null) {
            int x = s.getX();
            int y = s.getY();
            Image image = s.getImageIcon().getImage();
            int width = s.getLargeur();
            int height = s.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + s.getImageIcon());
        }
    }

    @Override
    public void draw(LoadButton l) {
        System.out.println("Drawing a load button using AWT");

        if (l.getImageIcon() != null && g != null) {
            int x = l.getX();
            int y = l.getY();
            Image image = l.getImageIcon().getImage();
            int width = l.getLargeur();
            int height = l.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + l.getImageIcon());
        }
    }

    @Override
    public void draw(TrashButton t) {
        System.out.println("Drawing a trash button using AWT");

        if (t.getImageIcon() != null && g != null) {
            int x = t.getX();
            int y = t.getY();
            Image image = t.getImageIcon().getImage();
            int width = t.getLargeur();
            int height = t.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + t.getImageIcon());
        }
    }

    @Override
    public void draw(UndoButton u) {
        System.out.println("Drawing an undo button using AWT");

        if (u.getImageIcon() != null && g != null) {
            int x = u.getX();
            int y = u.getY();
            Image image = u.getImageIcon().getImage();
            int width = u.getLargeur();
            int height = u.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + u.getImageIcon());
        }
    }

    @Override
    public void draw(RedoButton r) {
        System.out.println("Drawing a redo button using AWT");

        if (r.getImageIcon() != null && g != null) {
            int x = r.getX();
            int y = r.getY();
            Image image = r.getImageIcon().getImage();
            int width = r.getLargeur();
            int height = r.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + r.getImageIcon());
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

    @Override
    public void visiter(SaveButton s) {
        draw(s);
    }

    @Override
    public void visiter(LoadButton l) {
        draw(l);
    }

    @Override
    public void visiter(TrashButton t) {
        draw(t);
    }

    @Override
    public void visiter(UndoButton u) {
        draw(u);
    }

    @Override
    public void visiter(RedoButton r) {
        draw(r);
    }


    public void setGraphics(Graphics g) {
        this.g = g;
    }
}