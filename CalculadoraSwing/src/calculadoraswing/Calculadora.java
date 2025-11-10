
package calculadoraswing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculadora extends JPanel {
    private JTextField pantalla;
    private double numero1 = 0;
    private String operador = "";
    private boolean iniciarNuevoNumero = true;

    public Calculadora() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Pantalla de la calculadora
        pantalla = new JTextField("0");
        pantalla.setEditable(false);
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setFont(new Font("Arial", Font.BOLD, 24));
        pantalla.setPreferredSize(new Dimension(300, 50));
        add(pantalla, BorderLayout.NORTH);

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(5, 4, 5, 5));

        String[] botones = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C", "CE", "←", ""
        };

        for (String texto : botones) {
            if (texto.isEmpty()) continue; // Saltar botones vacíos
            
            JButton boton = new JButton(texto);
            boton.setFont(new Font("Arial", Font.BOLD, 18));
            boton.addActionListener(new ManejadorBoton());
            
            // Colores para diferentes tipos de botones
            if (texto.matches("[0-9.]")) {
                boton.setBackground(new Color(240, 240, 240));
            } else if (texto.matches("[+\\-*/=]")) {
                boton.setBackground(new Color(255, 200, 100));
            } else {
                boton.setBackground(new Color(220, 220, 220));
            }
            
            panelBotones.add(boton);
        }

        add(panelBotones, BorderLayout.CENTER);
    }

    private class ManejadorBoton implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String comando = e.getActionCommand();

            if (comando.matches("[0-9]")) {
                if (iniciarNuevoNumero) {
                    pantalla.setText(comando);
                    iniciarNuevoNumero = false;
                } else {
                    pantalla.setText(pantalla.getText() + comando);
                }
            } else if (comando.equals(".")) {
                if (!pantalla.getText().contains(".")) {
                    pantalla.setText(pantalla.getText() + ".");
                }
            } else if (comando.equals("C")) {
                pantalla.setText("0");
                numero1 = 0;
                operador = "";
                iniciarNuevoNumero = true;
            } else if (comando.equals("CE")) {
                pantalla.setText("0");
                iniciarNuevoNumero = true;
            } else if (comando.equals("←")) {
                String texto = pantalla.getText();
                if (texto.length() > 1) {
                    pantalla.setText(texto.substring(0, texto.length() - 1));
                } else {
                    pantalla.setText("0");
                }
            } else if (comando.matches("[+\\-*/]")) {
                numero1 = Double.parseDouble(pantalla.getText());
                operador = comando;
                iniciarNuevoNumero = true;
            } else if (comando.equals("=")) {
                calcularResultado();
            }
        }
    }

    private void calcularResultado() {
        double numero2 = Double.parseDouble(pantalla.getText());
        double resultado = 0;

        switch (operador) {
            case "+":
                resultado = numero1 + numero2;
                break;
            case "-":
                resultado = numero1 - numero2;
                break;
            case "*":
                resultado = numero1 * numero2;
                break;
            case "/":
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                } else {
                    pantalla.setText("Error: Div/0");
                    iniciarNuevoNumero = true;
                    return;
                }
                break;
        }

        pantalla.setText(String.valueOf(resultado));
        operador = "";
        iniciarNuevoNumero = true;
    }
}