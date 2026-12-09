/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public abstract class EquipoReparacion {

    private static int secuencia = 100;

    private final String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private EstadoOrden estado;
    private NivelUrgencia urgencia;
    private int horasManoObra;
    private boolean respaldoDatos;
    private boolean limpiezaInterna;

    public EquipoReparacion(String nombreCliente, String fallaReportada,
                            NivelUrgencia urgencia, int horasManoObra,
                            boolean respaldoDatos, boolean limpiezaInterna) {
        secuencia++;
        this.codigoOrden = "ORD-" + secuencia;
        this.estado = EstadoOrden.RECIBIDO;
        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        setHorasManoObra(horasManoObra);
        setRespaldoDatos(respaldoDatos);
        setLimpiezaInterna(limpiezaInterna);
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public final void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public String getFallaReportada() {
        return fallaReportada;
    }

    public final void setFallaReportada(String fallaReportada) {
        if (fallaReportada == null || fallaReportada.trim().length() < 5) {
            throw new IllegalArgumentException("La falla reportada debe tener al menos 5 caracteres.");
        }
        this.fallaReportada = fallaReportada.trim();
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public final void setEstado(EstadoOrden estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }
        this.estado = estado;
    }

    public NivelUrgencia getUrgencia() {
        return urgencia;
    }

    public final void setUrgencia(NivelUrgencia urgencia) {
        if (urgencia == null) {
            throw new IllegalArgumentException("La urgencia es obligatoria.");
        }
        this.urgencia = urgencia;
    }

    public int getHorasManoObra() {
        return horasManoObra;
    }

    public final void setHorasManoObra(int horasManoObra) {
        if (horasManoObra < 1 || horasManoObra > 40) {
            throw new IllegalArgumentException("Las horas de mano de obra deben estar entre 1 y 40.");
        }
        this.horasManoObra = horasManoObra;
    }

    public boolean isRespaldoDatos() {
        return respaldoDatos;
    }

    public final void setRespaldoDatos(boolean respaldoDatos) {
        this.respaldoDatos = respaldoDatos;
    }

    public boolean isLimpiezaInterna() {
        return limpiezaInterna;
    }

    public final void setLimpiezaInterna(boolean limpiezaInterna) {
        this.limpiezaInterna = limpiezaInterna;
    }

    public void avanzarEstado() {
        this.estado = this.estado.siguiente();
    }

    protected double calcularTotalConAdicionalesYUrgencia(double montoBaseEquipo) {
        if (urgencia == NivelUrgencia.GARANTIA) {
            return 0.0;
        }

        double subtotal = montoBaseEquipo;
        if (respaldoDatos) {
            subtotal += 200.0;
        }
        if (limpiezaInterna) {
            subtotal += 150.0;
        }
        if (urgencia == NivelUrgencia.PRIORITARIO) {
            subtotal *= 1.25;
        }
        return subtotal;
    }

    public abstract double calcularPresupuesto();

    public abstract String getEspecificacionTecnica();

    public abstract String getTipoEquipo();
}
//```[cite: 1, 2, 3]

//Crea esta clase, guarda (`Ctrl + S`) y dime si no te marca error para pasar a las tres subclases (`Smartphone`, `Laptop` y `ConsolaVideojuegos`).