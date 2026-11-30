/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.modelo;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Cristhian Navarro
 */
public class Reserva {
    private String idReserva;
    private Huesped huesped;
    private Propiedad propiedad;
    private int noches;
    private List<ServicioExtra> extras = new ArrayList<>();
    private boolean activa = true;

    public Reserva(String idReserva, Huesped huesped, Propiedad propiedad, int noches) {
        this.idReserva = idReserva;
        this.huesped = huesped;
        this.propiedad = propiedad;
        this.noches = noches;
    }

    public void agregarExtra(ServicioExtra extra) {
        if (extra != null) {
            extras.add(extra);
        }
    }

    public double calcularTotalExtras() {
        double total = 0;
        for (ServicioExtra ex : extras) {
            total += ex.getCosto();
        }
        return total;
    }

    public String getIdReserva() { return idReserva; }
    public Huesped getHuesped() { return huesped; }
    public Propiedad getPropiedad() { return propiedad; }
    public int getNoches() { return noches; }
    public List<ServicioExtra> getExtras() { return extras; }
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    @Override
    public String toString() {
        return idReserva + " | " + propiedad.getNombre() + " | " + huesped.getNombreCompleto();
    }
}
