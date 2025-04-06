package com.mondessin.app;

import com.mondessin.app.core.*;
import com.mondessin.app.observer.ListenerDessin;
import com.mondessin.app.behavior.*;
import com.mondessin.app.visitor.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;

public class App extends JFrame
{

    private AWT awtdrawer;
    private GestionnaireFormes gestionnaire;

    public App() {
        setTitle("Mon dessin");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        awtdrawer = new AWT();

        gestionnaire = new GestionnaireFormes();
        ListenerDessin listener = new ListenerDessin(awtdrawer);
        gestionnaire.addObserver(listener);

        Canvas canvas = new Canvas() {
            @Override
            public void paint(Graphics g) {
                awtdrawer.setGraphics(g);

                for ( AForme forme : gestionnaire.getFormes()){
                    forme.accept(awtdrawer);
                }
            }
        };

        add(canvas);
        setVisible(true);

        gestionnaire.ajouterForme(new Carre(800, 32, new ABehaviorForme(10, 10, "#000000") {})); // Toolbar
        gestionnaire.ajouterForme(new Carre(32, 568, new ABehaviorForme(10, 42, "#000000") {})); // FormesBar
        gestionnaire.ajouterForme(new Carre(768, 568, new ABehaviorForme(42, 42, "#000000") {})); // DrawArea

        canvas.repaint(); 

    }
    
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        App app = new App();
    }

}
