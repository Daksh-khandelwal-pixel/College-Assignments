package Expreiments.Exp15;

// LoginForm.java
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends Frame implements ActionListener {
    TextField user = new TextField(15);
    TextField pass = new TextField(15);
    Button    btn  = new Button("Login");
    Label     msg  = new Label();

    LoginForm() {
        setLayout(new FlowLayout());
        pass.setEchoChar('*');        // hide password chars
        add(new Label("Username:")); add(user);
        add(new Label("Password:")); add(pass);
        add(btn); add(msg);
        btn.addActionListener(this);  // register button listener
        setTitle("Login"); setSize(300, 160); setVisible(true);
        // close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
    }

    public void actionPerformed(ActionEvent e) {
        // simple hardcoded check
        if (user.getText().equals("admin") && pass.getText().equals("1234"))
            msg.setText("Login Successful!");
        else
            msg.setText("Invalid credentials!");
    }

    public static void main(String[] args) { new LoginForm(); }
}