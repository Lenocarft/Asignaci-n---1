
package calculadoraswing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ConvertidorTemperatura extends JPanel {
    private JTextField campoCelsius;
    private JTextField campoFahrenheit;
    private JButton botonCelsiusAFahrenheit;
    private JButton botonFahrenheitACelsius;
    private JButton botonLimpiar;

    public ConvertidorTemperatura() {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel titulo = new JLabel("Convertidor de Temperatura");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(titulo, gbc);

        // Etiqueta Celsius
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel etiquetaCelsius = new JLabel("Celsius (°C):");
        etiquetaCelsius.setFont(new Font("Arial", Font.PLAIN, 16));
        add(etiquetaCelsius, gbc);

        // Campo Celsius
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        campoCelsius = new JTextField(15);
        campoCelsius.setFont(new Font("Arial", Font.PLAIN, 16));
        add(campoCelsius, gbc);

        // Etiqueta Fahrenheit
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel etiquetaFahrenheit = new JLabel("Fahrenheit (°F):");
        etiquetaFahrenheit.setFont(new Font("Arial", Font.PLAIN, 16));
        add(etiquetaFahrenheit, gbc);

        // Campo Fahrenheit
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        campoFahrenheit = new JTextField(15);
        campoFahrenheit.setFont(new Font("Arial", Font.PLAIN, 16));
        add(campoFahrenheit, gbc);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        
        botonCelsiusAFahrenheit = new JButton("°C → °F");
        botonCelsiusAFahrenheit.setFont(new Font("Arial", Font.BOLD, 14));
        botonCelsiusAFahrenheit.setBackground(new Color(100, 150, 255));
        botonCelsiusAFahrenheit.setForeground(Color.WHITE);
        botonCelsiusAFahrenheit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertirCelsiusAFahrenheit();
            }
        });
        panelBotones.add(botonCelsiusAFahrenheit);

        botonFahrenheitACelsius = new JButton("°F → °C");
        botonFahrenheitACelsius.setFont(new Font("Arial", Font.BOLD, 14));
        botonFahrenheitACelsius.setBackground(new Color(255, 100, 100));
        botonFahrenheitACelsius.setForeground(Color.WHITE);
        botonFahrenheitACelsius.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertirFahrenheitACelsius();
            }
        });
        panelBotones.add(botonFahrenheitACelsius);

        botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setFont(new Font("Arial", Font.BOLD, 14));
        botonLimpiar.setBackground(new Color(150, 150, 150));
        botonLimpiar.setForeground(Color.WHITE);
        botonLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });
        panelBotones.add(botonLimpiar);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(panelBotones, gbc);

        // Panel de fórmulas
        JPanel panelFormulas = new JPanel(new GridLayout(2, 1, 5, 5));
        panelFormulas.setBorder(BorderFactory.createTitledBorder("Fórmulas"));
        panelFormulas.setBackground(new Color(240, 240, 255));
        
        JLabel formula1 = new JLabel("°F = (°C × 9/5) + 32");
        formula1.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelFormulas.add(formula1);
        
        JLabel formula2 = new JLabel("°C = (°F - 32) × 5/9");
        formula2.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelFormulas.add(formula2);

        gbc.gridy = 4;
        gbc.insets = new Insets(20, 5, 5, 5);
        add(panelFormulas, gbc);
    }

    private void convertirCelsiusAFahrenheit() {
        try {
            double celsius = Double.parseDouble(campoCelsius.getText());
            double fahrenheit = (celsius * 9.0 / 5.0) + 32;
            campoFahrenheit.setText(String.format("%.2f", fahrenheit));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Por favor ingrese un número válido en Celsius",
                "Error de entrada",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void convertirFahrenheitACelsius() {
        try {
            double fahrenheit = Double.parseDouble(campoFahrenheit.getText());
            double celsius = (fahrenheit - 32) * 5.0 / 9.0;
            campoCelsius.setText(String.format("%.2f", celsius));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Por favor ingrese un número válido en Fahrenheit",
                "Error de entrada",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        campoCelsius.setText("");
        campoFahrenheit.setText("");
        campoCelsius.requestFocus();
    }
}

