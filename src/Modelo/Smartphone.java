/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author GAM
 */
public class Smartphone extends EquipoReparacion {

    private SistemaOperativo sistemaOperativo;
    private boolean cambioPantalla;

    public Smartphone(String nombreCliente, String fallaReportada,
                      NivelUrgencia urgencia, int horasManoObra,
                      boolean respaldoDatos, boolean limpiezaInterna,
                      SistemaOperativo sistemaOperativo, boolean cambioPantalla) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        setSistemaOperativo(sistemaOperativo);
        setCambioPantalla(cambioPantalla);
    }

    public SistemaOperativo getSistemaOperativo() {
        return sistemaOperativo;
    }

    public final void setSistemaOperativo(SistemaOperativo sistemaOperativo) {
        if (sistemaOperativo == null) {
            throw new IllegalArgumentException("Selecciona Android o iOS.");
        }
        this.sistemaOperativo = sistemaOperativo;
    }

    public boolean isCambioPantalla() {
        return cambioPantalla;
    }

    public final void setCambioPantalla(boolean cambioPantalla) {
        this.cambioPantalla = cambioPantalla;
    }

    @Override
    public double calcularPresupuesto() {
        double base = getHorasManoObra() * 250.0;
        if (cambioPantalla) {
            base += 1800.0;
        }
        return calcularTotalConAdicionalesYUrgencia(base);
    }

    @Override
    public String getEspecificacionTecnica() {
        return sistemaOperativo.toString() + (cambioPantalla ? " | Cambio de pantalla" : " | Sin cambio de pantalla");
    }

    @Override
    public String getTipoEquipo() {
        return "Smartphone";
    }
}