package Expreiments.Exp15;
import java.applet.*;
import java.awt.*;

public class Smiling_Face {
    public void paint(Graphics g){
        g.setColor(Color.PINK);
        g.fillOval(50,50,50,50); // face circle

        g.setColor(Color.GREEN);
        g.fillOval(100,110,20,20); // left eye
        g.fillOval(180,110,20,20); // Right eye

        g.setColor(Color.MAGENTA);
        g.drawArc(90,130,120,80,0,-180);
    }
}
