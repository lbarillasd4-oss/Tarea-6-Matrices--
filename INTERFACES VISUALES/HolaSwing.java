import javax.swing.*;

public class HolaSwing {

    public static void main(String[] args) {

        // Creamos la ventana (JFrame)
        JFrame ventana = new JFrame("Mi App en Swing");
        ventana.setSize(300, 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Creamos un botón
        JButton boton = new JButton("¡Haz clic aquí!");

        // Acción del botón
        boton.addActionListener(e -> {
            JOptionPane.showMessageDialog(ventana, "¡Hola desde Swing!");
        });

        // Agregamos el botón a la ventana
        ventana.add(boton);

        // Mostramos la ventana
        ventana.setVisible(true);
    }
}