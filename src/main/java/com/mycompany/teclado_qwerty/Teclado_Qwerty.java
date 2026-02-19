/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.teclado_qwerty;

/**
 *
 * @author Manuel
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class Teclado_Qwerty extends JFrame {
    private JTextArea areaTexto;
    private boolean mayusculas = true; // empezamos en mayúsculas

    public Teclado_Qwerty() {
        
        super("Teclado Virtual QWERTY - Letras y Números");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 580);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Área de texto
        areaTexto = new JTextArea();
        areaTexto.setFont(new Font("Consolas", Font.PLAIN, 28));
        areaTexto.setEditable(false);
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);
        areaTexto.setBackground(new Color(30, 30, 40));
        areaTexto.setForeground(Color.WHITE);
        areaTexto.setCaretColor(Color.WHITE);
        JScrollPane scroll = new JScrollPane(areaTexto);
        add(scroll, BorderLayout.CENTER);

        // Panel teclado
        JPanel panelTeclado = new JPanel();
        panelTeclado.setLayout(new GridBagLayout());
        panelTeclado.setBackground(new Color(20, 20, 30));
        panelTeclado.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(4, 4, 4, 4);

        // Fila 1: Números
        String fila1 = "1234567890";
        agregarFila(panelTeclado, gbc, fila1, 0, 1.0);

        // Fila 2: QWERTYUIOP
        String fila2 = "QWERTYUIOP";
        agregarFila(panelTeclado, gbc, fila2, 1, 1.0);

        // Fila 3:   ASDFGHJKL
        String fila3 = "ASDFGHJKL";
        agregarFilaConIndent(panelTeclado, gbc, fila3, 2, 0.5); // media tecla indent

        // Fila 4:    ZXCVBNM   ← (borrar)
        String fila4 = "ZXCVBNM,";
        agregarFilaConIndent(panelTeclado, gbc, fila4, 3, 1.0);
        
        // Botón borrar en fila 4 (al final)
        gbc.gridx = 9;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.weightx = 1.2;
        JButton btnBorrar = crearBoton("←", "Backspace");
        btnBorrar.setBackground(new Color(180, 60, 60));
        panelTeclado.add(btnBorrar, gbc);

        // Fila 5: Espacio grande
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 10;
        gbc.weightx = 1.0;
        JButton btnEspacio = crearBoton("Espacio", " ");
        btnEspacio.setFont(new Font("Arial", Font.BOLD, 20));
        btnEspacio.setPreferredSize(new Dimension(100, 60));
        panelTeclado.add(btnEspacio, gbc);

        add(panelTeclado, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc, String letras, int fila, double weight) {
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.weightx = weight;

        for (int i = 0; i < letras.length(); i++) {
            gbc.gridx = i;
            String texto = String.valueOf(letras.charAt(i));
            panel.add(crearBoton(texto, texto), gbc);
        }
    }

    private void agregarFilaConIndent(JPanel panel, GridBagConstraints gbc, String letras, int fila, double weight) {
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.weightx = weight;

        // Indent (espacio vacío a la izquierda)
        gbc.gridx = 0;
        panel.add(Box.createHorizontalStrut(40), gbc); // \~media tecla

        for (int i = 0; i < letras.length(); i++) {
            gbc.gridx = i + 1;
            String texto = String.valueOf(letras.charAt(i));
            panel.add(crearBoton(texto, texto), gbc);
        }

        // Espacio restante a la derecha si es necesario
        if (letras.length() < 9) {
            gbc.gridx = letras.length() + 1;
            gbc.gridwidth = 10 - (letras.length() + 1);
            panel.add(Box.createHorizontalStrut(40), gbc);
        }
    }

    private JButton crearBoton(String textoVisible, String valor) {
        JButton btn = new JButton(textoVisible);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(50, 50, 70));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(70, 70));

        btn.addActionListener(e -> {
            
            if (valor.equals("Backspace")) {
                String texto = areaTexto.getText();
                if (!texto.isEmpty()) {
                    areaTexto.setText(texto.substring(0, texto.length() - 1));
                }
            } else {
                areaTexto.append(valor);
            }
            areaTexto.setCaretPosition(areaTexto.getDocument().getLength());
        });

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Teclado_Qwerty::new);
    }
}
