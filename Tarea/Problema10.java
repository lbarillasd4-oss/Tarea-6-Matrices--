import javax.swing.*;
import java.awt.event.*;

public class Problema10 extends JFrame implements ActionListener {

    JTextField user, pass;
    JButton boton;

    public Problema10() {
        setLayout(null);

        user = new JTextField();
        user.setBounds(50,50,120,30);
        add(user

        pass = new JTextField();
        pass.setBounds(50,100,120,30);
        add(pass);

        boton = new JButton("Login");
        boton.setBounds(50,150,100,30);
        add(boton);

        boton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if(user.getText().equals("juan") && pass.getText().equals("abc123"))
            setTitle("Correcto");
        else
            setTitle("Incorrecto");
    }

    public static void main(String[] args) {
        Problema10 f = new Problema10();
        f.setBounds(0,0,250,250);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}