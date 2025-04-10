package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;

import java.awt.*;
import javax.swing.ImageIcon;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public abstract class Abouton extends AForme {

    protected String imagePath;
    protected ImageIcon imageIcon;
    private int longueur;
    private int largeur;

    public Abouton(int longueur, int largeur, String imagePath, IBehaviorForme behavior) {
        super(behavior);
        this.imagePath = imagePath;
        this.longueur = longueur;
        this.largeur = largeur;

        File file = new File("src/main/resources/images/" + imagePath);

        if (file.exists()) {
            try {
                this.imageIcon = new ImageIcon(ImageIO.read(file));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.err.println("Image not found ABouton: " + imagePath);
            imageIcon = null;
        }
    
    }

    public String getPath() {
        return imagePath;
    }

    public ImageIcon getImageIcon() {
        return imageIcon;
    }

    public int getX() {
        return behavior.getX();
    }

    public int getY() {
        return behavior.getY();
    }

    public int getLongueur() {
        return longueur;
    }

    public int getLargeur() {
        return largeur;
    }

    @Override
    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    @Override
    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    @Override
    public void setRayon(int rayon) {

    }

    @Override
    public void resizeToFit(int maxSize) {
        // Not applicable for buttons
    }

    @Override
    public void restoreOriginalSize() {
        // Not applicable for buttons
    }


}