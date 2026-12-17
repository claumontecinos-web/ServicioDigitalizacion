package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;

public abstract class TrabajoDigitalizacion {
    private int id;
    private String codigo;
    private String descripcion;
    private LocalDate fecha;
    private String estado;
    private String nombreInstitucion;

    public TrabajoDigitalizacion() {
    }

    public TrabajoDigitalizacion(int id, String codigo, String descripcion, LocalDate fecha, String estado, String nombreInstitucion) {
        this.id = id;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        setEstado(estado);
        this.nombreInstitucion = nombreInstitucion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if(descripcion.trim().isEmpty())
            throw new IllegalArgumentException("la descripcion no puede estar vacio");
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if("Registrado".equalsIgnoreCase(estado) || "En proceso".equalsIgnoreCase(estado) || "Listo".equalsIgnoreCase(estado) || "Cerrado".equalsIgnoreCase(estado)){
            this.estado = estado;
        }else
            throw new IllegalArgumentException("estado no valido : ["+estado+"]");
    }

    public String getNombreInstitucion() {
        return nombreInstitucion;
    }

    public void setNombreInstitucion(String nombreInstitucion) {
        this.nombreInstitucion = nombreInstitucion;
    }

    public int getPrecioFinal(){
        return calcularPrecioFinal();
    }

    public abstract int calcularPrecioFinal();

    public abstract String getTipo();
}
