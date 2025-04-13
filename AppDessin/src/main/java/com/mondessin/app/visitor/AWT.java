package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.core.CompositeForme;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.LoadButton;
import com.mondessin.app.core.RedoButton;
import com.mondessin.app.core.TrashButton;
import com.mondessin.app.core.UndoButton;
import com.mondessin.app.core.AForme;
import com.mondessin.app.core.GestionnaireFormes;
import com.mondessin.app.behavior.ABehaviorForme;
import com.mondessin.app.behavior.ContourDecorator;
import com.mondessin.app.memento.Memento;
import com.mondessin.app.memento.MementoComposite;
import com.mondessin.app.memento.MoveCommand;
import com.mondessin.app.memento.ResizeCommand;
import com.mondessin.app.memento.Command;
import com.mondessin.app.memento.UndoManager;
import com.mondessin.app.memento.DeleteCommand;
import com.mondessin.app.memento.ChangeColorCommand;
import com.mondessin.app.memento.ChangeSize;

import java.io.Serializable;

import java.awt.*;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.ArrayList;

public class AWT implements IDrawForme, Serializable {

    private static final long serialVersionUID = 1L;

    private transient Graphics g;
    private GestionnaireFormes gestionnaire;
    private transient Canvas canvas;
    private transient AForme formeSelectionnee;
    private int origianlXForme, origianlYForme;
    private int offsetX, offsetY;
    private transient AForme clone_forme;

    private transient Rectangle selectionRect;
    private boolean selectionActive = false;
    private boolean draggingComposite = false;
    boolean fromFormesBar = false;
    private int startX, startY, endX, endY;

    private transient Memento memento = null;
    private transient MementoComposite mementoComposite = null;

    private transient UndoManager undoManager = new UndoManager();

    public AWT(GestionnaireFormes gestionnaire) {
        this.gestionnaire = gestionnaire;
        this.canvas = createCanvas();
    }

    public Canvas getCanvas() {
        return canvas;
    }

    private Canvas createCanvas() {
        return new Canvas() {
            BufferedImage buffer;
            @Override
            public void update(Graphics g) {
                paint(g);
            }

            @Override
            public void paint(Graphics g) {
                if (buffer == null) {
                    buffer = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
                }
                Graphics2D g2d = buffer.createGraphics();

                g2d.setColor(Color.WHITE);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                AWT.this.g = g2d;
                for (AForme forme : gestionnaire.getFormes()) {
                    forme.accept(AWT.this);
                }
                if (selectionRect != null) {
                    g2d.setColor(Color.RED);
                    g2d.drawRect(selectionRect.x, selectionRect.y, selectionRect.width, selectionRect.height);
                }

                g2d.dispose();  

                g.drawImage(buffer, 0, 0, null);

            }
        
        };
    }

    public String colortoHex(String color) {
        switch (color) {
            case "Red":
                return "#FF0000";
            case "Green":
                return "#00FF00";
            case "Blue":
                return "#0000FF";
            case "Yellow":
                return "#FFFF00";
            case "Black":
                return "#000000";
            case "White":
                return "#FFFFFF";
            default:
                return "#000000";
        }
    }

    public void initListeners() {
        canvas.setFocusable(true);
        canvas.addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                ClickVisitor clickVisitor = new ClickVisitor(e.getX(), e.getY(), undoManager, gestionnaire);
                clickVisitor.gererClick(gestionnaire.getFormes());
                formeSelectionnee = clickVisitor.getClickedForme();

                // clique droit
                if (e.getButton() == MouseEvent.BUTTON3) {
                    if(selectionRect != null && selectionRect.contains(e.getPoint())) {
                        PopupMenu popupMenu = new PopupMenu("Selection Rect");

                        MenuItem grouper = new MenuItem("Grouper");

                        popupMenu.add(grouper);
                        
                        canvas.add(popupMenu);

                        popupMenu.show(canvas, e.getX(), e.getY());

                        // bouton pour grouper un composite
                        grouper.addActionListener(ev -> {
                            CompositeForme groupe = new CompositeForme(endX, endY, new ABehaviorForme(0, 0, "#000000", true) {});
                    
                            List<AForme> formesAajouter = new ArrayList<>();
        
                            for (AForme forme : gestionnaire.getFormes()) {
                                if (forme.getX() > selectionRect.x && forme.getX() < selectionRect.x + selectionRect.width &&
                                forme.getY() > selectionRect.y && forme.getY() < selectionRect.y + selectionRect.height) {

                                    System.out.println("Forme sélectionnée : " + forme.getClass().getSimpleName());

                                    if (forme instanceof CompositeForme) {
                                        CompositeForme composite = (CompositeForme) forme;
                                        for (AForme child : composite.getFormes()) {
                                            if (!formesAajouter.contains(child)) {
                                                formesAajouter.add(child);
                                            }
                                        }                                
                                    } else {
                                        formesAajouter.add(forme);
                                    }
                                } 
                            }

                            for (AForme forme : formesAajouter) {
                                groupe.ajouterForme(forme);
                            }

                            groupe.updateContour();
                            gestionnaire.ajouterForme(groupe);

                            selectionRect = null;
                            canvas.repaint();
                        });

                    } else if (formeSelectionnee instanceof CompositeForme && isInCanvas(formeSelectionnee.getX(), formeSelectionnee.getY())) {
                        PopupMenu popupMenu = new PopupMenu("Composite Forme");

                        MenuItem dissocier = new MenuItem("Degrouper");

                        MenuItem changeColor = new MenuItem("Changer Couleur");

                        popupMenu.add(dissocier);
                        popupMenu.add(changeColor);

                        canvas.add(popupMenu);
                        popupMenu.show(canvas, e.getX(), e.getY());

                        dissocier.addActionListener(event -> {
                            CompositeForme composite = (CompositeForme) formeSelectionnee;
                            for (AForme forme : composite.getFormes()) {
                                gestionnaire.ajouterForme(forme);
                            }
                            gestionnaire.supprimerForme(composite);
                            canvas.repaint();
                        });

                        changeColor.addActionListener(event -> {
                            PopupMenu colorMenu = new PopupMenu("Chose a color");
                            String[] colors = {"Red", "Green", "Blue", "Yellow", "Black", "White"};

                            for (String color : colors) {
                                MenuItem colorItem = new MenuItem(color);
                                colorItem.addActionListener(event2 -> {
                                    String hexColor = colortoHex(color);
                                    for (AForme forme : ((CompositeForme) formeSelectionnee).getFormes()) {
                                        Memento memento = new Memento(forme.getX(), forme.getY(), forme.getLongueur(), forme.getLargeur(), forme.getBehavior().getColor(), forme.getRayon());
                                        Command changeColorCommand = new ChangeColorCommand(forme, hexColor, memento);
                                        undoManager.execute(changeColorCommand);
                                        canvas.repaint();
                                    }
                                });
                                colorMenu.add(colorItem);
                            }
                            canvas.add(colorMenu);
                            colorMenu.show(canvas, e.getX(), e.getY());
                        });

                    }

                    else if (formeSelectionnee != null && formeSelectionnee.getBehavior().isClonable()) {
                        if (isInFormesBar(e.getX(), e.getY())) {
                            return;
                        }
                        PopupMenu popupMenu = new PopupMenu();
                        MenuItem changeColor = new MenuItem("Changer Couleur");
                        MenuItem changeSize = new MenuItem("Changer Taille");

                        popupMenu.add(changeColor);
                        popupMenu.add(changeSize);

                        canvas.add(popupMenu);
                        popupMenu.show(canvas, e.getX(), e.getY());

                        PopupMenu colorMenu = new PopupMenu("Chose a color");
                        String[] colors = {"Red", "Green", "Blue", "Yellow", "Black", "White"};

                        for (String color : colors) {
                            MenuItem colorItem = new MenuItem(color);
                            colorItem.addActionListener(event -> {

                                    String hexColor = colortoHex(color);

                                    Memento memento = new Memento(formeSelectionnee.getX(), formeSelectionnee.getY(), formeSelectionnee.getLongueur(), formeSelectionnee.getLargeur(), formeSelectionnee.getBehavior().getColor(), formeSelectionnee.getRayon());
                                    Command changeColorCommand = new ChangeColorCommand(formeSelectionnee, hexColor, memento);
                                    undoManager.execute(changeColorCommand);

                                    canvas.repaint();
                                
                            });
                            colorMenu.add(colorItem);
                        }

                        changeColor.addActionListener(event -> {
                            canvas.add(colorMenu);
                            colorMenu.show(canvas, e.getX(), e.getY());
                        });

                        changeSize.addActionListener(event -> {

                            Frame sizeFrame = new Frame("Editer la taille de la forme");
                            sizeFrame.setLayout(new FlowLayout());
                            sizeFrame.setSize(250, 150);
                        
                            Label label_longueur = new Label("Largeur : ");
                            TextField field_longueur = new TextField(10);
                        
                            Label label_largeur = new Label("Longueur : ");
                            TextField field_largeur = new TextField(10);
                        
                            Button applyButton = new Button("Appliquer");
                        
                            if (formeSelectionnee instanceof Carre) {                                
                                sizeFrame.add(label_largeur);
                                sizeFrame.add(field_largeur);
                                sizeFrame.add(label_longueur);
                                sizeFrame.add(field_longueur);
                        
                                applyButton.addActionListener(e2 -> {
                                    try {
                                        int longueur = Integer.parseInt(field_longueur.getText());
                                        int largeur = Integer.parseInt(field_largeur.getText());

                                        Memento memento = new Memento(formeSelectionnee.getX(), formeSelectionnee.getY(), formeSelectionnee.getLongueur(), formeSelectionnee.getLargeur(), formeSelectionnee.getBehavior().getColor(), formeSelectionnee.getRayon());
                                        Command changeSizeCommand = new ChangeSize(formeSelectionnee, largeur, longueur, 0, memento);
                                        undoManager.execute(changeSizeCommand);

                                        canvas.repaint();
                                        sizeFrame.dispose();
                                    } catch (NumberFormatException ex) {
                                        System.out.println("Invalid number");
                                    }
                                });
                        
                            } else if (formeSelectionnee instanceof Cercle) {
                        
                                label_longueur.setText("Rayon : ");
                                sizeFrame.add(label_longueur);
                                sizeFrame.add(field_longueur);
                        
                                applyButton.addActionListener(e2 -> {
                                    try {
                                        int radius = Integer.parseInt(field_longueur.getText());

                                        Memento memento = new Memento(formeSelectionnee.getX(), formeSelectionnee.getY(), formeSelectionnee.getLongueur(), formeSelectionnee.getLargeur(), formeSelectionnee.getBehavior().getColor(), formeSelectionnee.getRayon());
                                        Command changeSizeCommand = new ChangeSize(formeSelectionnee, 0, 0, radius, memento);
                                        undoManager.execute(changeSizeCommand);

                                        canvas.repaint();
                                        sizeFrame.dispose();
                                    } catch (NumberFormatException ex) {
                                        System.out.println("Invalid number");
                                    }
                                });
                        
                            }
                        
                            sizeFrame.add(applyButton);
                            sizeFrame.setVisible(true);
                        });
                    }
                } 
                // clique gauche
                else if (e.getButton() == MouseEvent.BUTTON1) {
                    if (formeSelectionnee != null && formeSelectionnee.getBehavior().isClonable()) {
                        origianlXForme = formeSelectionnee.getX();
                        origianlYForme = formeSelectionnee.getY();

                        memento = new Memento(formeSelectionnee.getX(), formeSelectionnee.getY(), formeSelectionnee.getLongueur(), formeSelectionnee.getLargeur(), formeSelectionnee.getBehavior().getColor(), formeSelectionnee.getRayon());

                        offsetX = e.getX() - formeSelectionnee.getX();
                        offsetY = e.getY() - formeSelectionnee.getY();

                        if (isInFormesBar(e.getX(), e.getY())){
                            fromFormesBar = true;
                        }

                        if (formeSelectionnee instanceof CompositeForme) {
                            draggingComposite = true;

                            CompositeForme composite = (CompositeForme) formeSelectionnee;

                            mementoComposite = new MementoComposite(composite.saveToMemento(), composite.getFormes());
                        } 
                        
                    } else if (!formeSelectionnee.getBehavior().isClonable() && isInCanvas(e.getX(), e.getY())) {
                        formeSelectionnee = null;
                        startX = e.getX();
                        startY = e.getY();
                        selectionActive = true;
                        selectionRect = new Rectangle(startX, startY, 0, 0);
                    }
                    canvas.repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (formeSelectionnee != null){
                    resetContour(formeSelectionnee);
                }
                selectionActive = false;
                // Drag and drop
                if (formeSelectionnee != null && formeSelectionnee.getBehavior().isClonable()) {
                    try {
                        int newX = e.getX() - offsetX;
                        int newY = e.getY() - offsetY;
                
                        boolean fromCanvas = isInCanvas(origianlXForme, origianlYForme);
                        boolean toCanvas = isInCanvas(newX, newY);
                        boolean toFormesBar = isInFormesBar(newX, newY);
                        boolean inTrash = isInTrash(newX, newY);

                        if (draggingComposite) {
                            
                            CompositeForme composite = (CompositeForme) formeSelectionnee;


                            if (fromFormesBar) {
                                if(isInTrash(e.getX(), e.getY())){
                                    
                                    Memento delete_Memento = new Memento(composite.getX(), composite.getY(), composite.getLongueur(), composite.getLargeur(), composite.getBehavior().getColor(), composite.getRayon());
                                    gestionnaire.supprimerForme(clone_forme);

                                    Command deleteCommand = new DeleteCommand(composite, gestionnaire, delete_Memento, mementoComposite);
                                    undoManager.execute(deleteCommand);

                                    formeSelectionnee = null;
                                    selectionActive = false;
                                    selectionRect = null;
                                }
                                else if (toCanvas) {
                                    formeSelectionnee.restoreOriginalSize();
                                    clone_forme = null;
                                }
                                fromFormesBar = false;
                                
                                canvas.repaint();
                            } 
                            else if (isInFormesBar(e.getX() , e.getY() )) {
                                Point slot = getNextFormesBarSlot(gestionnaire.getFormes());
                                if (slot != null) {
                                    Command moveCommand = new MoveCommand(composite, slot.x, slot.y, memento, mementoComposite);
                                    undoManager.execute(moveCommand);

                                    Memento memento_resize = new Memento(origianlXForme, origianlYForme, composite.getLongueur(), composite.getLargeur(), composite.getBehavior().getColor(), composite.getRayon());
                                    Command resizeCommand = new ResizeCommand(composite, 20, memento_resize);
                                    undoManager.execute(resizeCommand);

                                    for (AForme forme : composite.getFormes()) {
                                        int relativeX = forme.getX() - composite.getX();
                                        int relativeY = forme.getY() - composite.getY();
                            
                                        Command movCommand  = new MoveCommand(forme, slot.x + relativeX, slot.y + relativeY, memento, mementoComposite);
                                        undoManager.execute(movCommand);
                                    }
                                    gestionnaire.ajouterForme(composite);
                                    canvas.repaint();
                                }
                                if (isInTrash(e.getX(), e.getY())) {
                                    Memento delete_Memento = new Memento(composite.getX(), composite.getY(), composite.getLongueur(), composite.getLargeur(), composite.getBehavior().getColor(), composite.getRayon());

                                    Command deleteCommand = new DeleteCommand(composite, gestionnaire, delete_Memento, mementoComposite);
                                    undoManager.execute(deleteCommand);
                                    selectionActive = false;
                                    selectionRect = null;
                                    canvas.repaint();
                                } 
                            } else if (isInCanvas(e.getX(), e.getY())) {

                                int correctedX = e.getX() - offsetX;
                                int correctedY = e.getY() - offsetY;

                                Command moveCommand = new MoveCommand(composite, correctedX, correctedY, memento, mementoComposite);
                                undoManager.execute(moveCommand);


                                composite.updateContour();
                                canvas.repaint();
                            }
                            formeSelectionnee = null;
                            draggingComposite = false;
                        }

                    else {

                        gestionnaire.supprimerForme(clone_forme);
                        clone_forme = null;


                        
                        // Shapes in FormesBar to Canvas
                        if ((fromFormesBar && toCanvas)) {
                            AForme clone = (AForme) formeSelectionnee.clone();
                    
                            Command movCommand  = new MoveCommand(clone, newX, newY, memento, null);
                            undoManager.execute(movCommand);

                            clone.restoreOriginalSize();
                            gestionnaire.ajouterForme(clone);
                            canvas.repaint();
                            fromFormesBar = false;

                        // Shapes in Canvas to Canvas
                        } else if (fromCanvas && toCanvas) {    
                            Command movCommand  = new MoveCommand(formeSelectionnee, newX, newY, memento, null);
                            undoManager.execute(movCommand);    
                                      
                            canvas.repaint();

                        // Shapes in Canvas to FormesBar
                        } else if (fromCanvas && toFormesBar) {
                            Point slot = getNextFormesBarSlot(gestionnaire.getFormes());
                            if (slot != null) {
                                if (inTrash) {
                                    Memento memento_sup = new Memento(origianlXForme,origianlYForme, formeSelectionnee.getLongueur(), formeSelectionnee.getLargeur(), formeSelectionnee.getBehavior().getColor(), formeSelectionnee.getRayon());
                                    Command deleteCommand = new DeleteCommand(formeSelectionnee, gestionnaire, memento_sup, null);
                                    undoManager.execute(deleteCommand);
                                    formeSelectionnee = null;
                                    selectionActive = false;
                                    selectionRect = null;
                                } else {
                                    Command movCommand  = new MoveCommand(formeSelectionnee, slot.x, slot.y, memento, null);
                                    undoManager.execute(movCommand);

                                    Memento memento_sup = new Memento(origianlXForme, origianlYForme, formeSelectionnee.getLongueur(), formeSelectionnee.getLargeur(), formeSelectionnee.getBehavior().getColor(), formeSelectionnee.getRayon());
                                    Command resizeCommand = new ResizeCommand(formeSelectionnee, 20, memento_sup);
                                    undoManager.execute(resizeCommand);
                                }
                                canvas.repaint();
                            } else {
                                System.out.println("Plus de place dans la FormesBar !");
                            }

                        // Shapes in FormesBar to Trash
                        } else if (fromFormesBar && toFormesBar) {
                            if (inTrash) {
                                Memento memento_sup = new Memento(origianlXForme, origianlYForme, formeSelectionnee.getLongueur(), formeSelectionnee.getLargeur(), formeSelectionnee.getBehavior().getColor(), formeSelectionnee.getRayon());
                                Command deleteCommand = new DeleteCommand(formeSelectionnee, gestionnaire, memento_sup, null);
                                undoManager.execute(deleteCommand);
                                canvas.repaint();
                            }    
                        }

                        formeSelectionnee = null;

                    }

                    } catch (CloneNotSupportedException ex) {
                        System.err.println("Clone not supported: " + ex.getMessage());
                    }
                    for (AForme forme : gestionnaire.getFormes()) {
                        if (forme instanceof CompositeForme) {
                            CompositeForme composite = (CompositeForme) forme;
                            composite.updateContour();
                        }
                    }
                    canvas.repaint();

                }
                
            }
        });

        canvas.addMouseMotionListener(new MouseMotionListener() {

            @Override
            public void mouseDragged(MouseEvent e) {
                if (draggingComposite && formeSelectionnee instanceof CompositeForme) {
                    CompositeForme composite = (CompositeForme) formeSelectionnee;

                    int newX = e.getX() - offsetX;
                    int newY = e.getY() - offsetY;

                    
                    if (fromFormesBar){
                        if (clone_forme == null) {
                            try {
                                clone_forme = (CompositeForme) composite.clone();
                                gestionnaire.ajouterForme(clone_forme);
                            } catch (CloneNotSupportedException ex) {
                                System.err.println("Clone not supported: " + ex.getMessage());
                            }
                        }
                        clone_forme.setX(newX);
                        clone_forme.setY(newY);
                        for (AForme forme : composite.getFormes()) {
                            int relativeX = forme.getX() - composite.getX();
                            int relativeY = forme.getY() - composite.getY();
                            forme.setX(newX + relativeX);
                            forme.setY(newY + relativeY);
                        }
                        
                    } else {
                        int deltaX = newX - composite.getX();
                        int deltaY = newY - composite.getY();
                        
                        composite.setX(deltaX + composite.getX());
                        composite.setY(deltaY + composite.getY());

                        for (AForme forme : composite.getFormes()) {
                            forme.setX(deltaX + forme.getX());
                            forme.setY(deltaY + forme.getY());
                        }
                    }

                    composite.updateContour();

                    canvas.repaint();
                }
                else if  (selectionActive) {
                    endX = e.getX();
                    endY = e.getY();
                    selectionRect.setBounds(Math.min(startX, endX), Math.min(startY, endY),
                            Math.abs(endX - startX), Math.abs(endY - startY));
                    canvas.repaint();
                }
                else if  (formeSelectionnee != null && formeSelectionnee.getBehavior().isClonable()) {
                    // Drag and drop


                    int newX = e.getX() - offsetX;
                    int newY = e.getY() - offsetY;

                    if (fromFormesBar){ 
                        if (clone_forme == null) {
                            try {
                                clone_forme = (AForme) formeSelectionnee.clone();
                                gestionnaire.ajouterForme(clone_forme);
                            } catch (CloneNotSupportedException ex) {
                                System.err.println("Clone not supported: " + ex.getMessage());
                            }
                        }
                        gestionnaire.deplacerForme(clone_forme, newX, newY);
                    } else {
                        gestionnaire.deplacerForme(formeSelectionnee, newX, newY);

                    }

              
                }
                canvas.repaint();
            }

            @Override
            public void mouseMoved(MouseEvent e) {
               
            }
        });
    }

    @Override
    public void draw(Cercle c) {
        if (g != null) {
            int x = c.getX();
            int y = c.getY();
            int rayon = c.getRayon();
            String color = c.getColor();
    
            g.setColor(Color.decode(color));
            g.fillOval(x, y, rayon, rayon);

            if (c.getBehavior() instanceof ContourDecorator) {
                ContourDecorator contour = (ContourDecorator) c.getBehavior();
                if (contour.hasContour()) {
                    g.setColor(Color.decode(contour.getContourColor()));
                    g.drawOval(x, y, rayon, rayon);
                }
            }
    
        }
    }
    
    @Override
    public void draw(Carre c) {
        if (g != null) {
            int x = c.getX();
            int y = c.getY();
            int longueur = c.getLongueur();
            int largeur = c.getLargeur();
            String color = c.getColor();

    
            g.setColor(Color.decode(color));
            g.fillRect(x, y, longueur, largeur);
    
            if (c.getBehavior() instanceof ContourDecorator && c.getBehavior().isClonable()) {
                ContourDecorator contour = (ContourDecorator) c.getBehavior();
                if (contour.hasContour()) {
                    g.setColor(Color.decode(contour.getContourColor()));
                    g.drawRect(x, y, longueur, largeur);
                }
            } else {
                g.setColor(Color.BLACK);
                g.drawRect(x, y, longueur, largeur);
            }
        }
    }

    @Override
    public void draw(CompositeForme cf) {
        for (AForme forme : cf.getFormes()) {
            if (forme instanceof Carre)
                draw((Carre) forme);
            else if (forme instanceof Cercle)
                draw((Cercle) forme);
        }
    }

    @Override
    public void draw(SaveButton s) {
        if (s.getImageIcon() != null && g != null) {
            int x = s.getX();
            int y = s.getY();
            Image image = s.getImageIcon().getImage();
            int width = s.getLargeur();
            int height = s.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + s.getImageIcon());
        }
    }

    @Override
    public void draw(LoadButton l) {
        if (l.getImageIcon() != null && g != null) {
            int x = l.getX();
            int y = l.getY();
            Image image = l.getImageIcon().getImage();
            int width = l.getLargeur();
            int height = l.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + l.getImageIcon());
        }
    }

    @Override
    public void draw(TrashButton t) {
        if (t.getImageIcon() != null && g != null) {
            int x = t.getX();
            int y = t.getY();
            Image image = t.getImageIcon().getImage();
            int width = t.getLargeur();
            int height = t.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + t.getImageIcon());
        }
    }

    @Override
    public void draw(UndoButton u) {
        if (u.getImageIcon() != null && g != null) {
            int x = u.getX();
            int y = u.getY();
            Image image = u.getImageIcon().getImage();
            int width = u.getLargeur();
            int height = u.getLongueur();
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + u.getImageIcon());
        }
    }

    @Override
    public void draw(RedoButton r) {
        if (r.getImageIcon() != null && g != null) {
            int x = r.getX();
            int y = r.getY();
            Image image = r.getImageIcon().getImage();
            int width = r.getLargeur();
            int height = r.getLongueur();

            
            Image new_image = image.getScaledInstance(width, height, Image.SCALE_DEFAULT);

            g.drawImage(new_image, x, y, null);
        } else {
            System.out.println("Image not found" + r.getImageIcon());
        }
    }

    @Override
    public void visiter(Cercle c) {
        draw(c);
    }

    @Override
    public void visiter(Carre c) {
        draw(c);
    }

    @Override
    public void visiter(SaveButton s) {
        draw(s);
    }

    @Override
    public void visiter(LoadButton l) {
        draw(l);
    }

    @Override
    public void visiter(TrashButton t) {
        draw(t);
    }

    @Override
    public void visiter(UndoButton u) {
        draw(u);
    }

    @Override
    public void visiter(RedoButton r) {
        draw(r);
    }

    @Override
    public void visiter(CompositeForme cf) {
        draw(cf);
    }


    public void setGraphics(Graphics g) {
        this.g = g;
    }

    boolean isInFormesBar(int x, int y) {
        return (x >= 0 && x <= UIDimension.LARGEUR_MENU && y >= UIDimension.LARGEUR_MENU && y <= UIDimension.HAUTEUR_FENETRE);
    }

    boolean isInCanvas(int x, int y) {
        return (x >= UIDimension.LARGEUR_MENU && x <= UIDimension.LARGEUR_FENETRE && y >= UIDimension.LARGEUR_MENU && y <= UIDimension.HAUTEUR_FENETRE);
    }

    boolean isInTrash(int x, int y) {
        return (x >= 0 && x <= UIDimension.LARGEUR_MENU && y >= UIDimension.HAUTEUR_FENETRE - (2* UIDimension.LARGEUR_MENU) - 10 && y <= UIDimension.HAUTEUR_FENETRE);
    }

    boolean isCompositeForme(int x, int y) {
        for (AForme forme : gestionnaire.getFormes()) {
            if (forme instanceof CompositeForme) {
                CompositeForme composite = (CompositeForme) forme;
                int compositeX = composite.getX();
                int compositeY = composite.getY();
                int compositeEndX = composite.getEndX();
                int compositeEndY = composite.getEndY();
                if (x >= compositeX && x <= compositeEndX && y >= compositeY && y <= compositeEndY) {
                    return true;
                }
            }
        }
        return false;
    }

    Point getNextFormesBarSlot(List<AForme> formes) {
        int startX = UIDimension.LARGEUR_MENU / 5;
        int startY = UIDimension.LARGEUR_MENU + 10;
        int slotHeight = UIDimension.TAILLE_BOUTON + 10;
        int maxY = UIDimension.HAUTEUR_FENETRE - (2*UIDimension.LARGEUR_MENU) - 10;
    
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

    private void resetContour(AForme forme) {
        if (forme instanceof CompositeForme) {
            CompositeForme composite = (CompositeForme) forme;
            for (AForme child : composite.getFormes()) {
                resetContour(child); 
            }
        } else if (forme.getBehavior() instanceof ContourDecorator) {
            ContourDecorator contour = (ContourDecorator) forme.getBehavior();
            contour.setContour(false); 
        }
    }

    public void setDefaultUI(){
        // UI
        gestionnaire.ajouterForme(new Carre(UIDimension.LARGEUR_FENETRE, UIDimension.LARGEUR_MENU, new ABehaviorForme(0, 0, "#BBBBBB", false) {})); 
        gestionnaire.ajouterForme(new Carre(UIDimension.LARGEUR_MENU, UIDimension.HAUTEUR_FENETRE - UIDimension.LARGEUR_MENU, 
            new ABehaviorForme(0, UIDimension.LARGEUR_MENU, "#BBBBBB", false) {})); 
        gestionnaire.ajouterForme(new Carre(UIDimension.LARGEUR_FENETRE - UIDimension.LARGEUR_MENU, UIDimension.HAUTEUR_FENETRE - UIDimension.LARGEUR_MENU, 
            new ABehaviorForme(UIDimension.LARGEUR_MENU, UIDimension.LARGEUR_MENU, "#FFFFFF" , false) {})); 

        // basic shapes
        gestionnaire.ajouterForme(new Carre(UIDimension.TAILLE_BOUTON, UIDimension.TAILLE_BOUTON, new ABehaviorForme(UIDimension.LARGEUR_MENU / 5, UIDimension.LARGEUR_MENU + 10, "#0000FF", true) {}));
        gestionnaire.ajouterForme(new Cercle(UIDimension.TAILLE_BOUTON, new ABehaviorForme(UIDimension.LARGEUR_MENU / 5 , UIDimension.LARGEUR_MENU * 2 + 10 , "#0000FF",true) {}));

        // buttons
        gestionnaire.ajouterForme(new SaveButton(UIDimension.TAILLE_BOUTON,UIDimension.TAILLE_BOUTON,new ABehaviorForme(UIDimension.LARGEUR_MENU / 5, UIDimension.LARGEUR_MENU / 5, "#000000", false) {}));
        gestionnaire.ajouterForme(new LoadButton(UIDimension.TAILLE_BOUTON,UIDimension.TAILLE_BOUTON,new ABehaviorForme(UIDimension.LARGEUR_MENU + 10, UIDimension.LARGEUR_MENU / 5, "#000000", false) {}));
        gestionnaire.ajouterForme(new UndoButton(UIDimension.TAILLE_BOUTON,UIDimension.TAILLE_BOUTON,new ABehaviorForme(UIDimension.LARGEUR_MENU * 2 + 10, UIDimension.LARGEUR_MENU / 5, "#000000", false) {}));
        gestionnaire.ajouterForme(new RedoButton(UIDimension.TAILLE_BOUTON,UIDimension.TAILLE_BOUTON,new ABehaviorForme(UIDimension.LARGEUR_MENU * 3 + 10, UIDimension.LARGEUR_MENU / 5, "#000000", false) {}));
        gestionnaire.ajouterForme(new TrashButton(UIDimension.TAILLE_BOUTON,UIDimension.TAILLE_BOUTON,new ABehaviorForme(UIDimension.LARGEUR_MENU / 5, UIDimension.HAUTEUR_FENETRE - (2*UIDimension.LARGEUR_MENU), "#000000", false) {}));

    }
}