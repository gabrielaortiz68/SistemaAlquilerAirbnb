/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.vista;

import com.mycompany.sistemaalquilerairbnb.controlador.AirbnbControlador;
import com.mycompany.sistemaalquilerairbnb.modelo.Propiedad;
import com.mycompany.sistemaalquilerairbnb.repositorio.RepositorioGenerico;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.*;
/**
 *
 * @author Home
 */
public class PanelPropiedad extends JPanel{
    
    
    private AirbnbControlador controlador;

    private Propiedad propiedadSeleccionada;

    private JLabel lblNombre;
    private JLabel lblCodigo;
    private JLabel lblAmbiente;
    private JLabel lblEstado;

    private JPanel panelCasas;

    private RepositorioGenerico<Propiedad> repositorio;

    private java.util.function.Consumer<Propiedad> accionSeleccion;

    public PanelPropiedad(
            AirbnbControlador controlador,
            java.util.function.Consumer<Propiedad> accionSeleccion) {

        this.controlador = controlador;
        this.accionSeleccion = accionSeleccion;

        repositorio = new RepositorioGenerico<>();

        for (Propiedad p : controlador.listarPropiedades()) {
            repositorio.agregar(p);
        }

        setLayout(new BorderLayout(15, 15));
        setBackground(Estilo.FONDO_APP);

        JLabel titulo = new JLabel("PROPIEDADES");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        add(titulo, BorderLayout.NORTH);

        panelCasas = new JPanel(new GridLayout(2, 2, 15, 15));
        panelCasas.setBackground(Estilo.FONDO_APP);

        cargarPropiedades();

        add(panelCasas, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();
        panelInferior.setLayout(
                new BoxLayout(panelInferior, BoxLayout.Y_AXIS)
        );

        panelInferior.setBackground(Estilo.TARJETA_BLANCA);
        panelInferior.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        lblNombre = new JLabel("Propiedad: Seleccione una casa");
        lblCodigo = new JLabel("Código: --");
        lblAmbiente = new JLabel("Ambiente: --");
        lblEstado = new JLabel("Estado: --");

        lblNombre.setFont(new Font("SansSerif", Font.BOLD, 17));

        panelInferior.add(lblNombre);
        panelInferior.add(lblCodigo);
        panelInferior.add(lblAmbiente);
        panelInferior.add(lblEstado);

        JLabel lblTituloAmbiente = new JLabel("Cambiar ambiente:");

        JPanel panelAmbientes = new JPanel();

        JButton btnRomantico = new JButton("Romántico");
        JButton btnVacacional = new JButton("Vacacional");

        panelAmbientes.add(btnRomantico);
        panelAmbientes.add(btnVacacional);

        panelInferior.add(lblTituloAmbiente);
        panelInferior.add(panelAmbientes);

        btnRomantico.addActionListener(e ->
                cambiarAmbiente("Romántico"));

        btnVacacional.addActionListener(e ->
                cambiarAmbiente("Vacacional"));

        JLabel lblTituloEstado = new JLabel("Estado de propiedad:");

        JPanel panelEstados = new JPanel();

        JButton btnDisponible = new JButton("Disponible");
        JButton btnOcupado = new JButton("Ocupado");
        JButton btnLimpieza = new JButton("En Limpieza");

        panelEstados.add(btnDisponible);
        panelEstados.add(btnOcupado);
        panelEstados.add(btnLimpieza);

        panelInferior.add(lblTituloEstado);
        panelInferior.add(panelEstados);

        btnDisponible.addActionListener(e ->
                cambiarEstado("Disponible"));

        btnOcupado.addActionListener(e ->
                cambiarEstado("Ocupado"));

        btnLimpieza.addActionListener(e ->
                cambiarEstado("En Limpieza"));

        JButton btnContinuar = new JButton("Continuar con reserva");

        btnContinuar.setBackground(Estilo.CORAL_PRINCIPAL);
        btnContinuar.setForeground(Estilo.TARJETA_BLANCA);

        btnContinuar.addActionListener(e -> {

            if (propiedadSeleccionada == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione una propiedad primero."
                );
                return;
            }

            if (!propiedadSeleccionada.getEstado()
                    .equalsIgnoreCase("Disponible")) {

                JOptionPane.showMessageDialog(
                        this,
                        "La propiedad no está disponible."
                );

                return;
            }

            accionSeleccion.accept(propiedadSeleccionada);
        });

        panelInferior.add(btnContinuar);

        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargarPropiedades() {

    List<Propiedad> propiedades = repositorio.listarTodos();

    panelCasas.removeAll();

    for (Propiedad propiedad : propiedades) {

        JButton btnCasa = new JButton(
                "<html><center>"
                + "🏠<br>"
                + propiedad.getNombre()
                + "<br>"
                + "<br><nobr>" + propiedad.getEstado() + "</nobr>"
                + "&nbsp;&nbsp;&nbsp;&nbsp;</center></html>"
        );

        btnCasa.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnCasa.setBackground(Estilo.TARJETA_BLANCA);
        btnCasa.setFocusPainted(false);

        // Evitar que el texto se comprima demasiado
        btnCasa.setHorizontalAlignment(SwingConstants.CENTER);
        btnCasa.setVerticalAlignment(SwingConstants.CENTER);
        btnCasa.setMargin(new Insets(10, 10, 10, 10));

        btnCasa.addActionListener(e ->
                seleccionarPropiedad(propiedad));

        panelCasas.add(btnCasa);
    }

    panelCasas.revalidate();
    panelCasas.repaint();
}

    private void seleccionarPropiedad(Propiedad propiedad) {

        propiedadSeleccionada = propiedad;

        lblNombre.setText("Propiedad: " + propiedad.getNombre());
        lblCodigo.setText("Código: " + propiedad.getCodigo());
        lblAmbiente.setText("Ambiente: " + propiedad.getAmbiente());
        lblEstado.setText("Estado: " + propiedad.getEstado());

        actualizarColorEstado();
    }

    private void cambiarAmbiente(String ambiente) {

        if (propiedadSeleccionada == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una propiedad primero."
            );
            return;
        }

        propiedadSeleccionada.setAmbiente(ambiente);

        lblAmbiente.setText("Ambiente: " + ambiente);
    }

    private void cambiarEstado(String estado) {

        if (propiedadSeleccionada == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una propiedad primero."
            );
            return;
        }

        propiedadSeleccionada.setEstado(estado);

        lblEstado.setText("Estado: " + estado);

        actualizarColorEstado();
        cargarPropiedades();
    }

    private void actualizarColorEstado() {

        String estado = propiedadSeleccionada.getEstado();

        if (estado.equalsIgnoreCase("Disponible")) {
            lblEstado.setForeground(Color.GREEN);
        } else if (estado.equalsIgnoreCase("Ocupado")) {
            lblEstado.setForeground(Color.RED);
        } else if (estado.equalsIgnoreCase("En Limpieza")) {
            lblEstado.setForeground(Color.ORANGE);
        }
    }
}
    

