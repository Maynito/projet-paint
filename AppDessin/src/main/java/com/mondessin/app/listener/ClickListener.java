package com.mondessin.app.listener;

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


public class ClickListener extends MouseAdapter {
    private AWT awtdrawer;
    private GestionnaireFormes gestionnaire;
    private Canvas canvas;
    private AForme formeSelectionnee;
    private int offsetX, offsetY;

    public ClickListener(AWT awtdrawer, GestionnaireFormes gestionnaire, Canvas canvas) {
        this.awtdrawer = awtdrawer;
        this.gestionnaire = gestionnaire;
        this.canvas = canvas;
    }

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
            int newX = e.getX() - offsetX;
            int newY = e.getY() - offsetY;

            // Logique de déplacement ou clonage des formes...
            handleShapeMovement(newX, newY);

            formeSelectionnee = null;
        }
    }

    private void handleShapeMovement(int newX, int newY) {
        // Vérifie la position actuelle de la forme
        boolean fromFormesBar = isInFormesBar(formeSelectionnee.getX(), formeSelectionnee.getY());
        boolean fromCanvas = isInCanvas(formeSelectionnee.getX(), formeSelectionnee.getY());
        
        // Vérifie la nouvelle position de la forme
        boolean toCanvas = isInCanvas(newX, newY);
        boolean toFormesBar = isInFormesBar(newX, newY);
        boolean inTrash = isInTrash(newX, newY);
    
        try {
            // Déplacement d'une forme de la FormesBar vers le Canvas
            if (fromFormesBar && toCanvas) {
                AForme clone = (AForme) formeSelectionnee.clone();
                clone.setX(newX);
                clone.setY(newY);
                gestionnaire.ajouterForme(clone);
                canvas.repaint();
    
            // Déplacement d'une forme du Canvas vers le Canvas
            } else if (fromCanvas && toCanvas) {
                formeSelectionnee.setX(newX);
                formeSelectionnee.setY(newY);
                canvas.repaint();
    
            // Déplacement d'une forme du Canvas vers la FormesBar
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
    
            // Déplacement d'une forme de la FormesBar vers la poubelle
            } else if (fromFormesBar && toFormesBar) {
                if (inTrash) {
                    gestionnaire.supprimerForme(formeSelectionnee);
                    canvas.repaint();
                }    
            }
        } catch (CloneNotSupportedException ex) {
            System.err.println("Clone not supported: " + ex.getMessage());
        }
    
        formeSelectionnee = null;  // Réinitialise la forme sélectionnée après le mouvement
    }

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
}