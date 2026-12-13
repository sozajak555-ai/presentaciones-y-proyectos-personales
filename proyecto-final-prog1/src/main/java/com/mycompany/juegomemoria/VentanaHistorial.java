package com.mycompany.juegomemoria;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

// Pantalla 3 - Historial (Parte 5).
// Esta ventana NO crea jugadores: los recibe por el constructor.
// Asi se puede hacer y probar sin las ventanas de acceso y de juego.
public class VentanaHistorial extends JFrame {

    // ===== Datos que llegan de las otras ventanas =====
    // Quedan "vacios" aqui; los llena el constructor con lo que mande
    // la ventana del juego (el arreglo de jugadores y su contador de usados).
    private Jugador[] jugadores;
    private int cantidadJugadores;
    private JFrame ventanaAnterior; // a donde vuelve el boton "Volver"

    // ===== Componentes con nombre propio =====
    private JLabel lblTitulo;
    private JTable tablaJugadores;
    private DefaultTableModel modeloTabla;
    private JLabel lblMejorPorcentaje;
    private JButton btnVolver;

    public VentanaHistorial(Jugador[] jugadores, int cantidadJugadores, JFrame ventanaAnterior) {
        this.jugadores = jugadores;
        this.cantidadJugadores = cantidadJugadores;
        this.ventanaAnterior = ventanaAnterior;

        setTitle("Juego de Memoria - Historial");
        setSize(520, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        armarVentana();
        cargarDatos();
    }

    private void armarVentana() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        lblTitulo = new JLabel("Jugadores registrados");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        String[] columnas = {"Usuario", "Jugadas", "Ganadas", "%"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false; // la tabla es solo para ver
            }
        };
        tablaJugadores = new JTable(modeloTabla);
        panelPrincipal.add(new JScrollPane(tablaJugadores), BorderLayout.CENTER);

        JPanel panelAbajo = new JPanel(new BorderLayout());
        lblMejorPorcentaje = new JLabel(" ");
        lblMejorPorcentaje.setFont(new Font("Arial", Font.BOLD, 13));
        lblMejorPorcentaje.setForeground(new Color(0, 128, 0));
        panelAbajo.add(lblMejorPorcentaje, BorderLayout.NORTH);

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnVolver = new JButton("Volver");
        btnVolver.addActionListener(e -> volver());
        panelBoton.add(btnVolver);
        panelAbajo.add(panelBoton, BorderLayout.SOUTH);

        panelPrincipal.add(panelAbajo, BorderLayout.SOUTH);
        add(panelPrincipal);
    }

    private void cargarDatos() {
        // Si todavia no hay jugadores, se dice en vez de mostrar la tabla vacia.
        if (jugadores == null || cantidadJugadores == 0) {
            tablaJugadores.setVisible(false);
            lblMejorPorcentaje.setText("Todavia no hay jugadores registrados.");
            lblMejorPorcentaje.setForeground(Color.RED);
            lblMejorPorcentaje.setHorizontalAlignment(SwingConstants.CENTER);
            return;
        }

        Jugador mejor = null;

        // Se recorre hasta el contador de usados, no hasta jugadores.length
        for (int i = 0; i < cantidadJugadores; i++) {
            Jugador j = jugadores[i];
            modeloTabla.addRow(new Object[]{
                j.getUsuario(),
                j.getPartidasJugadas(),
                j.getPartidasGanadas(),
                String.format("%.1f", j.calcularPorcentaje())
            });

            // Para el mejor porcentaje solo cuentan los que ya jugaron
            if (j.getPartidasJugadas() > 0) {
                if (mejor == null || j.calcularPorcentaje() > mejor.calcularPorcentaje()) {
                    mejor = j;
                }
            }
        }

        if (mejor == null) {
            lblMejorPorcentaje.setText("Nadie ha jugado una partida todavia.");
        } else {
            lblMejorPorcentaje.setText("Mejor porcentaje: " + mejor.getUsuario()
                    + " (" + String.format("%.1f", mejor.calcularPorcentaje()) + " %)");
        }
    }

    private void volver() {
        if (ventanaAnterior != null) {
            ventanaAnterior.setVisible(true);
        }
        dispose(); // cierra solo esta ventana, no el programa
    }

    // ===== SOLO PARA PROBAR mientras no estan las otras ventanas =====
    // Cuando todo este conectado, este main se puede borrar.
    public static void main(String[] args) {
        Jugador[] prueba = new Jugador[10];
        int cantidad = 0;

        prueba[cantidad] = new Jugador("anarojas", "123");
        prueba[cantidad].setPartidasJugadas(4);
        prueba[cantidad].setPartidasGanadas(3);
        cantidad++;

        prueba[cantidad] = new Jugador("dsolis", "123");
        prueba[cantidad].setPartidasJugadas(6);
        prueba[cantidad].setPartidasGanadas(2);
        cantidad++;

        prueba[cantidad] = new Jugador("mvargas", "123");
        prueba[cantidad].setPartidasJugadas(2);
        prueba[cantidad].setPartidasGanadas(2);
        cantidad++;

        VentanaHistorial v = new VentanaHistorial(prueba, cantidad, null);
        v.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        v.setVisible(true);

        // Para probar el caso "sin jugadores", cambien la linea de arriba por:
        // new VentanaHistorial(prueba, 0, null).setVisible(true);
    }
}
