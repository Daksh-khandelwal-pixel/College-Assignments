package Expreiments.Exp16;

// MouseEvents.java
import java.awt.*;
import java.awt.event.*;

public class MouseEvents extends Frame implements MouseListener {
    Label lbl = new Label("Perform a mouse action...", Label.CENTER);

    MouseEvents() {
        add(lbl);
        addMouseListener(this);   // register mouse listener
        setTitle("Mouse Events"); setSize(350, 200); setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
    }

    public void mouseClicked(MouseEvent e)  { lbl.setText("Clicked at (" + e.getX() + ", " + e.getY() + ")"); }
    public void mousePressed(MouseEvent e)  { lbl.setText("Mouse Pressed"); }
    public void mouseReleased(MouseEvent e) { lbl.setText("Mouse Released"); }
    public void mouseEntered(MouseEvent e)  { lbl.setText("Mouse Entered window"); }
    public void mouseExited(MouseEvent e)   { lbl.setText("Mouse Exited window"); }

    public static void main(String[] args) { new MouseEvents(); }
}