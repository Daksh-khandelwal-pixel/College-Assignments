package Expreiments.Exp16;

// KeyEvents.java
import java.awt.*;
import java.awt.event.*;

public class KeyEvents extends Frame implements KeyListener {
    Label     lbl = new Label("Press any key...", Label.CENTER);
    TextField tf  = new TextField(20);

    KeyEvents() {
        setLayout(new FlowLayout());
        add(new Label("Type here:")); add(tf); add(lbl);
        tf.addKeyListener(this);    // register key listener on text field
        setTitle("Key Events"); setSize(350, 150); setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
    }

    public void keyPressed(KeyEvent e)  { lbl.setText("Pressed:  " + e.getKeyChar()); }
    public void keyReleased(KeyEvent e) { lbl.setText("Released: " + e.getKeyChar()); }
    public void keyTyped(KeyEvent e)    { lbl.setText("Typed:    " + e.getKeyChar()); }

    public static void main(String[] args) { new KeyEvents(); }
}
