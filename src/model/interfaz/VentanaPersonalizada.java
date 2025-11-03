package model.interfaz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPersonalizada extends JFrame {
    private int contador = 0; // variable para contar los clics
    private JLabel etiquetaContador; // muestra el número en pantalla

    public VentanaPersonalizada() {

        setTitle("Mi Ventana Personalizada");

        setSize(500, 400);
        setLocation(400, 200);



        Image icono = Toolkit.getDefaultToolkit().getImage("icono.png");
        setIconImage(icono);


        JMenuBar barraMenu = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        menuArchivo.add(itemSalir);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());


        etiquetaContador = new JLabel("Contador: " + contador);
        panel.add(etiquetaContador);


        JButton botonAumentar = new JButton("Aumentar");


        botonAumentar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                contador++;
                etiquetaContador.setText("Contador: " + contador);
            }
        });

        panel.add(botonAumentar);

        add(panel);
        setVisible(true);

        JLabel etiquetaMensaje = new JLabel("Texto original");

        panel.add(etiquetaMensaje);

        JButton botonCambiarTexto = new JButton("Cambiar texto");

        botonCambiarTexto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                etiquetaMensaje.setText("¡Texto cambiado!");
            }

        });
        panel.add(botonCambiarTexto);
    }
}