
package calculadoraswing;

import javax.swing.*;
import java.awt.*;

public class AplicacionPrincipal extends JFrame {
    private JTabbedPane pestanas;
    private Calculadora calculadora;
    private ConvertidorTemperatura convertidor;

    public AplicacionPrincipal() {
        // Configuración de la ventana principal
        setTitle("Calculadora y Convertidor de Temperatura");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 550);
        setLocationRelativeTo(null); // Centrar en la pantalla
        setResizable(false);

        // Crear el panel de pestañas
        pestanas = new JTabbedPane();
        pestanas.setFont(new Font("Arial", Font.BOLD, 14));

        // Crear las instancias de calculadora y convertidor
        calculadora = new Calculadora();
        convertidor = new ConvertidorTemperatura();

        // Agregar las pestañas con iconos opcionales
        pestanas.addTab("Calculadora", null, calculadora, "Calculadora básica");
        pestanas.addTab("Convertidor °C/°F", null, convertidor, "Convertidor de temperatura");

        // Agregar el panel de pestañas a la ventana
        add(pestanas);

        // Crear la barra de menú
        crearBarraMenu();
    }

    private void crearBarraMenu() {
        JMenuBar barraMenu = new JMenuBar();

        // Menú Archivo
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> System.exit(0));
        menuArchivo.add(itemSalir);

        // Menú Ayuda
        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de");
        itemAcercaDe.addActionListener(e -> mostrarAcercaDe());
        menuAyuda.add(itemAcercaDe);

        // Agregar menús a la barra
        barraMenu.add(menuArchivo);
        barraMenu.add(menuAyuda);

        setJMenuBar(barraMenu);
    }

    private void mostrarAcercaDe() {
        JOptionPane.showMessageDialog(this,
            "Calculadora y Convertidor de Temperatura\n" +
            "Versión 1.0\n\n" +
            "Características:\n" +
            "• Calculadora básica con operaciones matemáticas\n" +
            "• Convertidor de temperatura (Celsius ↔ Fahrenheit)\n" +
            "• Interfaz gráfica intuitiva\n\n" +
            "Desarrollado con Java Swing",
            "Acerca de",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // Usar el Look and Feel del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Crear y mostrar la aplicación en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                AplicacionPrincipal app = new AplicacionPrincipal();
                app.setVisible(true);
            }
        });
    }
}