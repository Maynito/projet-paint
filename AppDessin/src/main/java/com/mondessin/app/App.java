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

public class App extends JFrame
{

    private AWT awtdrawer;
    private GestionnaireFormes gestionnaire;
    
    private AForme formeSelectionnee = null;
    private int offsetX, offsetY;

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

        canvas.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
        
                // Si on clique sur une forme dans la FormesBar
                for (int i = gestionnaire.getFormes().size() - 1; i >= 0; i--) {
                    AForme f = gestionnaire.getFormes().get(i);
                    IBehaviorForme behavior = f.getBehavior();
                    if (f.estDansZone(x, y) && behavior.isClonable()) {
                        formeSelectionnee = f;
                        offsetX = x - f.getX();
                        offsetY = y - f.getY();
                        break;
                    }
                }
            }
        
            @Override
            public void mouseReleased(MouseEvent e) {
                if (formeSelectionnee != null) {
                    try {
                        // Clone la forme sélectionnée
                        AForme clone = (AForme) formeSelectionnee.clone();
                        clone.setX(e.getX() - offsetX);
                        clone.setY(e.getY() - offsetY);
                        gestionnaire.ajouterForme(clone);  // Ajoute la forme clonée
                        formeSelectionnee = null;
                        canvas.repaint();
                    } catch (CloneNotSupportedException ex) {
                        System.err.println("Clone not supported: " + ex.getMessage());
                    }
                }
            }
        });

        add(canvas);
        setVisible(true);

        // interfaces
        gestionnaire.ajouterForme(new Carre(800, 32, new ABehaviorForme(10, 10, "#FFFFFF", false) {})); 
        gestionnaire.ajouterForme(new Carre(32, 568, new ABehaviorForme(10, 42, "#FFFFFF", false) {})); 
        gestionnaire.ajouterForme(new Carre(768, 568, new ABehaviorForme(42, 42, "#FFFFFF" , false) {})); 

        // basic shapes
        gestionnaire.ajouterForme(new Carre(20, 20, new ABehaviorForme(14, 46, "#0000FF", true) {}));
        gestionnaire.ajouterForme(new Cercle(20, new ABehaviorForme(14, 74, "#0000FF",true) {}));

        // buttons
        gestionnaire.ajouterForme(new SaveButton(24,24,new ABehaviorForme(14, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new LoadButton(24,24,new ABehaviorForme(42, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new UndoButton(24,24,new ABehaviorForme(70, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new RedoButton(24,24,new ABehaviorForme(98, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new TrashButton(24,24,new ABehaviorForme(14, 572, "#000000", false) {}));

        canvas.repaint(); 

    }
    
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        App app = new App();
    }

}
