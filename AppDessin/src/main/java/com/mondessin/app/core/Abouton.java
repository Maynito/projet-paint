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

    public Abouton(String imagePath, IBehaviorForme behavior) {
        super(behavior);
        this.imagePath = imagePath;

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

}