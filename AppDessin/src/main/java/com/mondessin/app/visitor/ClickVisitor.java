package com.mondessin.app.visitor;


import java.awt.FileDialog;
import java.awt.Frame;
import java.io.IOException;
import java.util.List;

import com.mondessin.app.behavior.ContourDecorator;
import com.mondessin.app.core.*;
import com.mondessin.app.memento.UndoManager;

public class ClickVisitor implements IVisitor {

    private int mouseX;
    private int mouseY;
    private UndoManager undoManager;

    private AForme clickedForme;

    private GestionnaireFormes gestionnaire;


    public ClickVisitor(int mouseX, int mouseY, UndoManager undoManager, GestionnaireFormes gestionnaire) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        this.undoManager = undoManager;
        this.gestionnaire = gestionnaire;
    }

    private boolean isInside(int x, int y, int width, int height) {
        return (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height);
    }

    private boolean isInsideComposite(int x, int y, int endX, int endY) {
        return (mouseX >= x && mouseX <= endX && mouseY >= y && mouseY <= endY);
    }

    private boolean isInsideCircle(int centerX, int centerY, int radius) {
        int dx = mouseX - (centerX + radius / 2);
        int dy = mouseY - (centerY + radius / 2);
        return dx * dx + dy * dy <= (radius / 2) * (radius / 2);
    }

    public void gererClick(List<AForme> formes) {
        clickedForme = null;

        for (int i = formes.size() - 1; i >= 0; i--) { 
            AForme forme = formes.get(i);
            forme.accept(this);
            if (clickedForme != null) {
                break;
            }
        }
    }


    @Override
    public void visiter(Cercle c) {
        if (isInsideCircle(c.getX(), c.getY(), c.getRayon())) {
            clickedForme = c;

            if (c.getBehavior() instanceof ContourDecorator) {
                ContourDecorator decorator = (ContourDecorator) c.getBehavior();
                decorator.setContour(!decorator.hasContour());
            } else {
                c.setBehavior(new ContourDecorator(c.getBehavior()));
                ((ContourDecorator) c.getBehavior()).setContour(true);
            }
        }
    }

    @Override
    public void visiter(Carre c) {
        if (isInside(c.getX(), c.getY(), c.getLongueur(), c.getLargeur())) {
            clickedForme = c;

            if (c.getBehavior() instanceof ContourDecorator) {
                ContourDecorator decorator = (ContourDecorator) c.getBehavior();
                decorator.setContour(!decorator.hasContour());
            } else {
                c.setBehavior(new ContourDecorator(c.getBehavior()));
                ((ContourDecorator) c.getBehavior()).setContour(true);
            }
        }
    }

    @Override
    public void visiter(CompositeForme c) {
        for (int i = c.getFormes().size() - 1; i >= 0; i--) {
            AForme forme = c.getFormes().get(i);
            forme.accept(this);
            if (clickedForme != null) {
                return;
            }
        }
        for (AForme forme : c.getFormes()) {
            if (forme.getBehavior() instanceof ContourDecorator) {
                ContourDecorator decorator = (ContourDecorator) forme.getBehavior();
                decorator.setContour(!decorator.hasContour());
            } else {
                forme.setBehavior(new ContourDecorator(forme.getBehavior()));
                ((ContourDecorator) forme.getBehavior()).setContour(true);
            }
        }
        if (isInsideComposite(c.getX(), c.getY(), c.getEndX(), c.getEndY())) {
            clickedForme = c;
        }
    }

    @Override
    public void visiter(LoadButton l) {
        if (isInside(l.getX(), l.getY(), l.getLongueur(), l.getLargeur())) {
            clickedForme = l;
            FileDialog fileDialog = new FileDialog((Frame) null, "Charger un fichier", FileDialog.LOAD);
            fileDialog.setVisible(true);
        
            String directory = fileDialog.getDirectory();
            String fileName = fileDialog.getFile();
        
            if (directory != null && fileName != null) {
                String filePath = directory + fileName;
                try {
                    SaveLoad.loadFromFileBinary(gestionnaire, filePath);
                    System.out.println("Document chargé avec succès depuis : " + filePath);
                } catch (IOException | ClassNotFoundException e) {
                    System.err.println("Erreur lors du chargement des formes : " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public void visiter(SaveButton s) {
        if (isInside(s.getX(), s.getY(), s.getLongueur(), s.getLargeur())) {
            clickedForme = s;
            FileDialog fileDialog = new FileDialog((Frame) null, "Sauvegarder le fichier", FileDialog.SAVE);
            fileDialog.setFile("document.dessin");
            fileDialog.setVisible(true);

            String directory = fileDialog.getDirectory();
            String fileName = fileDialog.getFile();

            if (directory != null && fileName != null) {
                String filePath = directory + fileName;
                try {
                    SaveLoad.saveToFileBinary(gestionnaire, filePath);
                    System.out.println("Document sauvegardé avec succès dans : " + filePath);
                } catch (IOException e) {
                    System.err.println("Erreur lors de la sauvegarde du fichier : " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
        
    }

    @Override 
    public void visiter(TrashButton t) {
        if (isInside(t.getX(), t.getY(), t.getLongueur(), t.getLargeur())) {
            clickedForme = t;
        }
    }

    @Override
    public void visiter(UndoButton u) {
        if (isInside(u.getX(), u.getY(), u.getLongueur(), u.getLargeur())) {
            clickedForme = u;
            if (undoManager.canUndo()) {
                undoManager.undo();
            } else {
                System.out.println("No actions to undo.");
            }
        }
    }

    @Override
    public void visiter(RedoButton r) {
        if (isInside(r.getX(), r.getY(), r.getLongueur(), r.getLargeur())) {
            clickedForme = r;
            if (undoManager.canRedo()) {
                undoManager.redo(); 
            } else {
                System.out.println("No actions to redo.");
            }
        }
    }

    public AForme getClickedForme() {
        return clickedForme;
    }


}