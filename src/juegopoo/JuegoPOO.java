/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package juegopoo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import personajes.*;

public class JuegoPOO extends JFrame {
    // Componentes de la interfaz
    private JComboBox<String> comboJugador1, comboJugador2;
    private JButton btnIniciar, btnAtacar;
    private JTextArea areaBatalla;
    private JLabel imagenJugador1, imagenJugador2;

    // Objetos de los personajes
    private Personaje jugador1, jugador2;

    // Control del turno
    private boolean turnoJugador1 = true;

    public JuegoPOO() {
        setTitle("Arena de Clases - Batalla POO");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // usamos layout manual

        // ComboBoxes
        comboJugador1 = new JComboBox<>(new String[]{"Guerrero", "Mago", "Arquero", "Hechicero", "Necromante"});
        comboJugador2 = new JComboBox<>(new String[]{"Guerrero", "Mago", "Arquero", "Hechicero", "Necromante"});
        comboJugador1.setBounds(30, 20, 150, 25);
        comboJugador2.setBounds(500, 20, 150, 25);

        // Botones
        btnIniciar = new JButton("Iniciar Batalla");
        btnAtacar = new JButton("Atacar");
        btnIniciar.setBounds(270, 20, 150, 25);
        btnAtacar.setBounds(270, 55, 150, 25);
        btnAtacar.setEnabled(false);

        // Área de texto
        areaBatalla = new JTextArea();
        areaBatalla.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaBatalla);
        scroll.setBounds(30, 250, 620, 100);

        // Imágenes
        imagenJugador1 = new JLabel();
        imagenJugador1.setBounds(30, 90, 150, 150);
        imagenJugador1.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        imagenJugador2 = new JLabel();
        imagenJugador2.setBounds(500, 90, 150, 150);
        imagenJugador2.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        // Agregamos a la ventana
        add(comboJugador1);
        add(comboJugador2);
        add(btnIniciar);
        add(btnAtacar);
        add(scroll);
        add(imagenJugador1);
        add(imagenJugador2);

        // Listeners
        comboJugador1.addActionListener(e -> {
            mostrarImagen(comboJugador1.getSelectedItem().toString(), 1);
        });

        comboJugador2.addActionListener(e -> {
            mostrarImagen(comboJugador2.getSelectedItem().toString(), 2);
        });

        btnIniciar.addActionListener(e -> iniciarBatalla());
        btnAtacar.addActionListener(e -> realizarAtaque());

        setVisible(true);
    }

    private void iniciarBatalla() {
        jugador1 = crearPersonaje(comboJugador1.getSelectedItem().toString(), "Jugador 1");
        jugador2 = crearPersonaje(comboJugador2.getSelectedItem().toString(), "Jugador 2");

        areaBatalla.setText("¡Batalla iniciada!\nTurno del Jugador 1\n");
        btnAtacar.setEnabled(true);
    }

    private void realizarAtaque() {
        if (turnoJugador1) {
            jugador1.atacar(jugador2);
            areaBatalla.append("Jugador 1 atacó a Jugador 2. Vida restante: " + jugador2.getVida() + "\n");
        } else {
            jugador2.atacar(jugador1);
            areaBatalla.append("Jugador 2 atacó a Jugador 1. Vida restante: " + jugador1.getVida() + "\n");
        }

        if (!jugador1.estaVivo() || !jugador2.estaVivo()) {
            String ganador = jugador1.estaVivo() ? "Jugador 1" : "Jugador 2";
            areaBatalla.append("¡Fin del juego! Ganador: " + ganador + "\n");
            btnAtacar.setEnabled(false);
        }

        turnoJugador1 = !turnoJugador1;
    }

    private Personaje crearPersonaje(String tipo, String nombre) {
        switch (tipo) {
            case "Guerrero": return new Guerrero(nombre);
            case "Mago": return new Mago(nombre);
            case "Arquero": return new Arquero(nombre);
            case "Hechicero": return new Hechicero(nombre);
            case "Necromante": return new Necromante(nombre);
            default: return null;
        }
    }

    // Muestra imagen en el JLabel correspondiente
    private void mostrarImagen(String tipo, int jugador) {
        String archivo = "/imagenes/" + tipo.toLowerCase() + ".png";
        java.net.URL url = getClass().getResource(archivo);

        if (url != null) {
            ImageIcon icon = new ImageIcon(url);
            Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            if (jugador == 1) {
                imagenJugador1.setIcon(new ImageIcon(img));
            } else {
                imagenJugador2.setIcon(new ImageIcon(img));
            }
        } else {
            if (jugador == 1) imagenJugador1.setIcon(null);
            else imagenJugador2.setIcon(null);
        }
    }

    public static void main(String[] args) {
        new JuegoPOO();
    }
}

