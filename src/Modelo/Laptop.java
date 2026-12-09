/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author GAM
 */

public class Laptop extends EquipoReparacion {

    private boolean esGamer;
    private boolean requiereRepuestoImportado;

    public Laptop(String nombreCliente, String fallaReportada,
                  NivelUrgencia urgencia, int horasManoObra,
                  boolean respaldoDatos, boolean limpiezaInterna,
                  boolean esGamer, boolean requiereRepuestoImportado) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        setEsGamer(esGamer);
        setRequiereRepuestoImportado(requiereRepuestoImportado);
    }

    public boolean isEsGamer() {
        return esGamer;
    }

    public final void setEsGamer(boolean esGamer) {
        this.esGamer = esGamer;
    }

    public boolean isRequiereRepuestoImportado() {
        return requiereRepuestoImportado;
    }

    public final void setRequiereRepuestoImportado(boolean requiereRepuestoImportado) {
        this.requiereRepuestoImportado = requiereRepuestoImportado;
    }

    @Override
    public double calcularPresupuesto() {
        double tarifaHora = esGamer ? 500.0 : 350.0;
        double base = getHorasManoObra() * tarifaHora;
        if (requiereRepuestoImportado) {
            base += 1200.0;
        }
        return calcularTotalConAdicionalesYUrgencia(base);
    }

    @Override
    public String getEspecificacionTecnica() {
        return (esGamer ? "Gamer" : "Normal") + " | " + (requiereRepuestoImportado ? "Repuesto importado" : "Repuesto local");
    }

    @Override
    public String getTipoEquipo() {
        return "Laptop";
    }
}
