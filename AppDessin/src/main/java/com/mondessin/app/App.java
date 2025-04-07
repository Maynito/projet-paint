package com.mondessin.app;

import com.mondessin.app.core.*;
import com.mondessin.app.observer.ListenerDessin;
import com.mondessin.app.behavior.*;
import com.mondessin.app.visitor.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.ArrayList;

public class App extends JFrame
{

    private AWT awtdrawer;
    private GestionnaireFormes gestionnaire;


    public App() {
        setTitle("Mon dessin");
        setSize(900, 700);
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

        App app = new App();
    }

}
