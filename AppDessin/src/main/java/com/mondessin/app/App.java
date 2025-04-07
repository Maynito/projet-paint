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
    
    private AForme formeSelectionnee = null;
    private int offsetX, offsetY;

    boolean isInFormesBar(int x, int y) {
        return (x >= 10 && x < 42 && y >= 10 && y <= 600);
    }

    boolean isInCanvas(int x, int y) {
        return (x >= 42 && x <= 810 && y >= 42 && y <= 610);
    }

    boolean isInTrash(int x, int y) {
        return (x >= 14 && x <= 38 && y >= 572 && y <= 596);
    }

    Point getNextFormesBarSlot(List<AForme> formes) {
        int startX = 14;
        int startY = 42;
        int slotHeight = 34;
        int maxY = 600;
    
        for (int y = startY; y + slotHeight <= maxY; y += slotHeight) {
            boolean slotOccupied = false;
    
            for (AForme f : formes) {
                if (isInFormesBar(f.getX(), f.getY())) {
                    if (Math.abs(f.getY() - y) < slotHeight / 2) {
                        slotOccupied = true;
                        break;
                    }
                }
            }
    
            if (!slotOccupied) {
                return new Point(startX, y);
            }
        }
    
        return null; 
    }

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

                ClickVisitor clickVisitor = new ClickVisitor(x, y);

                clickVisitor.gererClick(gestionnaire.getFormes());

                if (clickVisitor.getClickedForme() != null) {
                    formeSelectionnee = clickVisitor.getClickedForme();
                    offsetX = x - formeSelectionnee.getX();
                    offsetY = y - formeSelectionnee.getY();
                }
        
            }
        
            @Override
            public void mouseReleased(MouseEvent e) {
                if (formeSelectionnee != null && formeSelectionnee.getBehavior().isClonable()) {
                    try {
                        int newX = e.getX() - offsetX;
                        int newY = e.getY() - offsetY;

                        boolean fromFormesBar = isInFormesBar(formeSelectionnee.getX(), formeSelectionnee.getY());
                        boolean fromCanvas = isInCanvas(formeSelectionnee.getX(), formeSelectionnee.getY());
                        boolean toCanvas = isInCanvas(newX, newY);
                        boolean toFormesBar = isInFormesBar(newX, newY);
                        boolean inTrash = isInTrash(newX, newY);
                        
                        // Shapes in FormesBar to Canvas
                        if ((fromFormesBar && toCanvas)) {
                            AForme clone = (AForme) formeSelectionnee.clone();
                            clone.setX(newX);
                            clone.setY(newY);
                            gestionnaire.ajouterForme(clone);
                            canvas.repaint();

                        // Shapes in Canvas to Canvas
                        } else if (fromCanvas && toCanvas) {
                            formeSelectionnee.setX(newX);
                            formeSelectionnee.setY(newY);
                            canvas.repaint();

                        // Shapes in Canvas to FormesBar
                        } else if (fromCanvas && toFormesBar) {
                            AForme clone = (AForme) formeSelectionnee.clone();
                            Point slot = getNextFormesBarSlot(gestionnaire.getFormes());
                            if (slot != null) {
                                if (inTrash) {
                                    gestionnaire.supprimerForme(formeSelectionnee);
                                } else {
                                    clone.setX(slot.x);
                                    clone.setY(slot.y);
                                    gestionnaire.ajouterForme(clone);
                                }
                                canvas.repaint();
                            } else {
                                System.out.println("Plus de place dans la FormesBar !");
                            }

                        // Shapes in FormesBar to Trash
                        } else if (fromFormesBar && toFormesBar) {
                            if (inTrash) {
                                gestionnaire.supprimerForme(formeSelectionnee);
                                canvas.repaint();
                            }    
                        }

                        formeSelectionnee = null;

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
        gestionnaire.ajouterForme(new Cercle(20, new ABehaviorForme(14, 80, "#0000FF",true) {}));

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
