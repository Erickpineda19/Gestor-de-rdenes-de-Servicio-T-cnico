/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicio;

/**
 *
 * @author GAM
 */


import java.util.ArrayList;
import java.util.List;
import Modelo.EquipoReparacion;
import Modelo.EstadoOrden;

public class GestorTaller {

    private final List<EquipoReparacion> ordenes = new ArrayList<>();

    public void agregarOrden(EquipoReparacion orden) {
        if (orden == null) {
            throw new IllegalArgumentException("La orden no puede ser nula.");
        }
        ordenes.add(orden);
    }

    public EquipoReparacion buscarOrden(String codigoOrden) {
        for (EquipoReparacion orden : ordenes) {
            if (orden.getCodigoOrden().equalsIgnoreCase(codigoOrden)) {
                return orden;
            }
        }
        return null;
    }

    public List<EquipoReparacion> obtenerOrdenesFiltradas(String filtroEstado) {
        List<EquipoReparacion> salida = new ArrayList<>();
        if (filtroEstado == null || filtroEstado.equalsIgnoreCase("TODOS")) {
            salida.addAll(ordenes);
            return salida;
        }

        EstadoOrden estado = EstadoOrden.valueOf(filtroEstado);
        for (EquipoReparacion orden : ordenes) {
            if (orden.getEstado() == estado) {
                salida.add(orden);
            }
        }
        return salida;
    }

    public double calcularRecaudacionTotal(List<EquipoReparacion> lista) {
        double suma = 0.0;
        for (EquipoReparacion orden : lista) {
            suma += orden.calcularPresupuesto();
        }
        return suma;
    }
}


