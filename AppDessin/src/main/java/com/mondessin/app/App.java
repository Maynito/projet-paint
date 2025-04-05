package com.mondessin.app;

import com.mondessin.app.core.*;
import com.mondessin.app.behavior.*;
import com.mondessin.app.visitor.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;




/**
 * Hello world!
 *
 */
public class App extends JFrame
{

    private AWT awtdrawer;

    public App() {
        setTitle("Mon dessin");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Canvas canvas = new Canvas() {
            @Override
            public void paint(Graphics g) {
                awtdrawer.setGraphics(g);

                // Create Toolbar
                Carre toolbar = new Carre(800, 32, new ABehaviorForme(10,10,"#000000"){});
                awtdrawer.visiter(toolbar);

                // Create FormesBar
                Carre formesBar = new Carre(32, 568, new ABehaviorForme(10,42,"#000000"){});
                awtdrawer.visiter(formesBar);

                // Create DrawArea
                Carre drawArea = new Carre(768, 568, new ABehaviorForme(42,42,"#000000"){});
                awtdrawer.visiter(drawArea);
            }
        };

        add(canvas);
        setVisible(true);

    }
    
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        App app = new App();
        app.awtdrawer = new AWT();
    }

}
