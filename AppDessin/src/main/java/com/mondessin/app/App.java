package com.mondessin.app;

import com.mondessin.app.core.*;
import com.mondessin.app.visitor.*;

import javax.swing.JFrame;
import java.awt.*;

public class App extends JFrame
{

    private AWT awtdrawer;


    public App() {
        setTitle("Mon dessin");
        setSize(UIDimension.LARGEUR_FENETRE, UIDimension.HAUTEUR_FENETRE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        awtdrawer = new AWT(new GestionnaireFormes());
        awtdrawer.initListeners();
        awtdrawer.setDefaultUI();

        Canvas canvas = awtdrawer.getCanvas();
        add(canvas);
        setVisible(true);

        canvas.repaint();


    }
    
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        new App();
    }

}
