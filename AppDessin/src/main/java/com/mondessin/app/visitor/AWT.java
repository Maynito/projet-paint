package com.mondessin.app.visitor;

import com.mondessin.app.core.Carre;
import com.mondessin.app.core.Cercle;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.LoadButton;
import com.mondessin.app.core.RedoButton;
import com.mondessin.app.core.SaveButton;
import com.mondessin.app.core.TrashButton;
import com.mondessin.app.core.UndoButton;
import com.mondessin.app.core.AForme;
import com.mondessin.app.core.GestionnaireFormes;
import com.mondessin.app.visitor.IDrawForme;
import com.mondessin.app.visitor.IVisitor;
import com.mondessin.app.behavior.ABehaviorForme;
import com.mondessin.app.visitor.ClickVisitor;

import java.awt.*;

import javax.swing.ImageIcon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.ArrayList;


public class AWT implements IDrawForme {

    private Graphics g;
    private GestionnaireFormes gestionnaire;
    private Canvas canvas;
    private AForme formeSelectionnee;
    private int offsetX, offsetY;
    private AForme clone_forme;

    private Rectangle selectionRect;
    private boolean selectionActive = false;
    private int startX, startY, endX, endY;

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
                ClickVisitor clickVisitor = new ClickVisitor(e.getX(), e.getY());
                clickVisitor.gererClick(gestionnaire.getFormes());
                formeSelectionnee = clickVisitor.getClickedForme();
                // clique droit
                if (e.getButton() == MouseEvent.BUTTON3) {
                    if (formeSelectionnee != null && formeSelectionnee.getBehavior().isClonable()) {
                        PopupMenu popupMenu = new PopupMenu();
                        MenuItem changeColor = new MenuItem("Change Color");
                        MenuItem changeSize = new MenuItem("Change Size");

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
                                    formeSelectionnee.getBehavior().setColor(hexColor);
                                    canvas.repaint();
                                
                            });
                            colorMenu.add(colorItem);
                        }

                        changeColor.addActionListener(event -> {
                            canvas.add(colorMenu);
                            colorMenu.show(canvas, e.getX(), e.getY());
                        });

                        changeSize.addActionListener(event -> {
                            Frame sizeFrame = new Frame("Edit Size");
                            sizeFrame.setLayout(new FlowLayout());
                            sizeFrame.setSize(250, 150);
                        
                            // Exemples de composants partagés
                            Label label1 = new Label();
                            TextField field1 = new TextField(10);
                        
                            Label label2 = new Label();
                            TextField field2 = new TextField(10);
                        
                            Button applyButton = new Button("Apply");
                        
                            if (formeSelectionnee instanceof Carre) {                                
                                sizeFrame.add(label1);
                                sizeFrame.add(field1);
                                sizeFrame.add(label2);
                                sizeFrame.add(field2);
                        
                                applyButton.addActionListener(e2 -> {
                                    try {
                                        int longueur = Integer.parseInt(field1.getText());
                                        int largeur = Integer.parseInt(field2.getText());
                                        formeSelectionnee.setLongueur(longueur);
                                        formeSelectionnee.setLargeur(largeur);
                                        canvas.repaint();
                                        sizeFrame.dispose();
                                    } catch (NumberFormatException ex) {
                                        System.out.println("Invalid number");
                                    }
                                });
                        
                            } else if (formeSelectionnee instanceof Cercle) {
                        
                                sizeFrame.add(label1);
                                sizeFrame.add(field1);
                        
                                applyButton.addActionListener(e2 -> {
                                    try {
                                        int radius = Integer.parseInt(field1.getText());
                                        formeSelectionnee.setRayon(radius);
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
                        offsetX = e.getX() - formeSelectionnee.getX();
                        offsetY = e.getY() - formeSelectionnee.getY();
                    } else {
                        formeSelectionnee = null;
                        startX = e.getX();
                        startY = e.getY();
                        selectionActive = true;
                        selectionRect = new Rectangle(startX, startY, 0, 0);
                    }
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                gestionnaire.supprimerForme(clone_forme);
                clone_forme = null;
                if (selectionActive) {
                    selectionActive = false;
                    canvas.repaint();
                    selectionRect = null;
                }
                // Drag and drop logic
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
                            clone.restoreOriginalSize();
                            gestionnaire.ajouterForme(clone);
                            canvas.repaint();

                        // Shapes in Canvas to Canvas
                        } else if (fromCanvas && toCanvas) {
                            formeSelectionnee.setX(newX);
                            formeSelectionnee.setY(newY);
                            canvas.repaint();

                        // Shapes in Canvas to FormesBar
                        } else if (fromCanvas && toFormesBar) {
                            Point slot = getNextFormesBarSlot(gestionnaire.getFormes());
                            if (slot != null) {
                                if (inTrash) {
                                    gestionnaire.supprimerForme(formeSelectionnee);
                                    formeSelectionnee = null;
                                    selectionActive = false;
                                    selectionRect = null;
                                } else {
                                    formeSelectionnee.resizeToFit(22);
                                    formeSelectionnee.setX(slot.x);
                                    formeSelectionnee.setY(slot.y);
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

        canvas.addMouseMotionListener(new MouseMotionListener() {

            @Override
            public void mouseDragged(MouseEvent e) {
                // Logic for dragging and selecting shapes
                if (selectionActive) {
                    endX = e.getX();
                    endY = e.getY();
                    selectionRect.setBounds(Math.min(startX, endX), Math.min(startY, endY),
                            Math.abs(endX - startX), Math.abs(endY - startY));
                    canvas.repaint();
                }
                if (formeSelectionnee != null && formeSelectionnee.getBehavior().isClonable() && gestionnaire.getFormes().contains(formeSelectionnee)) {
                    // Drag and drop logic
                    if (clone_forme == null) {
                        try {
                            clone_forme = (AForme) formeSelectionnee.clone();
                            gestionnaire.ajouterForme(clone_forme);
                        } catch (CloneNotSupportedException ex) {
                            System.err.println("Clone not supported: " + ex.getMessage());
                        }
                    }
                    int newX = e.getX() - offsetX;
                    int newY = e.getY() - offsetY;
                    clone_forme.setX(newX);
                    clone_forme.setY(newY);

                    canvas.repaint();
                }
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                // Logic for mouse movement
            }
        });
    }

    @Override
    public void draw(Cercle c) {
        System.out.println("Drawing a circle using AWT");
        if (g != null) {
            int x = c.getX();
            int y = c.getY();
            int rayon = c.getRayon();
            String color = c.getColor();
    
            // Remplissage
            g.setColor(Color.decode(color));
            g.fillOval(x, y, rayon, rayon);
    
            // Contour noir
            g.setColor(Color.BLACK);
            g.drawOval(x, y, rayon, rayon);
        }
    }
    
    @Override
    public void draw(Carre c) {
        System.out.println("Drawing a square using AWT");
        if (g != null) {
            int x = c.getX();
            int y = c.getY();
            int longueur = c.getLongueur();
            int largeur = c.getLargeur();
            String color = c.getColor();

    
            // Remplissage
            g.setColor(Color.decode(color));
            g.fillRect(x, y, longueur, largeur);
    
            // Contour noir
            g.setColor(Color.BLACK);
            g.drawRect(x, y, longueur, largeur);
        }
    }

    @Override
    public void draw(SaveButton s) {
        System.out.println("Drawing a save button using AWT");
        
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
        System.out.println("Drawing a load button using AWT");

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
        System.out.println("Drawing a trash button using AWT");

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
        System.out.println("Drawing an undo button using AWT");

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
        System.out.println("Drawing a redo button using AWT");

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


    public void setGraphics(Graphics g) {
        this.g = g;
    }

    boolean isInFormesBar(int x, int y) {
        return (x >= 10 && x <= 42 && y >= 10 && y <= 600);
    }

    boolean isInCanvas(int x, int y) {
        return (x >= 42 && x <= 810 && y >= 42 && y <= 610);
    }

    boolean isInTrash(int x, int y) {
        return (x >= 10 && x <= 42 && y >= 572 && y <= 596);
    }

    Point getNextFormesBarSlot(List<AForme> formes) {
        int startX = 16;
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

    public void setDefaultUI(){
        // TODO : add constant for the size of the canvas
        gestionnaire.ajouterForme(new Carre(800, 32, new ABehaviorForme(10, 10, "#BBBBBB", false) {})); 
        gestionnaire.ajouterForme(new Carre(32, 568, new ABehaviorForme(10, 42, "#BBBBBB", false) {})); 
        gestionnaire.ajouterForme(new Carre(768, 568, new ABehaviorForme(42, 42, "#FFFFFF" , false) {})); 

        // basic shapes
        gestionnaire.ajouterForme(new Carre(20, 20, new ABehaviorForme(16, 46, "#0000FF", true) {}));
        gestionnaire.ajouterForme(new Cercle(20, new ABehaviorForme(16, 80, "#0000FF",true) {}));

        // buttons
        gestionnaire.ajouterForme(new SaveButton(24,24,new ABehaviorForme(14, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new LoadButton(24,24,new ABehaviorForme(42, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new UndoButton(24,24,new ABehaviorForme(70, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new RedoButton(24,24,new ABehaviorForme(98, 14, "#000000", false) {}));
        gestionnaire.ajouterForme(new TrashButton(24,24,new ABehaviorForme(14, 572, "#000000", false) {}));

    }
}