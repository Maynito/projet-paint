package com.mondessin.app.core;

import com.mondessin.app.behavior.IBehaviorForme;

import javax.swing.ImageIcon;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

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

        try (InputStream is = getClass().getResourceAsStream("/images/" + imagePath)) {
            if (is != null) {
                this.imageIcon = new ImageIcon(ImageIO.read(is));
            } else {
                System.err.println("Image not found ABouton: " + imagePath);
                imageIcon = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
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