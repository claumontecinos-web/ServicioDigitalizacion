package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;

public abstract class TrabajoDigitalizacion {
    private int id;
    private String codigo;
    private String descripcion;
    private LocalDate fecha;
    private String estado;

    public TrabajoDigitalizacion() {
    }

    public TrabajoDigitalizacion(int id, String codigo, String descripcion, LocalDate fecha, String estado) {
        this.id = id;
        setCodigo(codigo);
        setDescripcion(descripcion);
        this.fecha = fecha;
        this.estado = estado;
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
        if("Registrado".equals(estado) || "En proceso".equals(estado) || "Listo".equals(estado) || "Cerrado".equals(estado)){
            this.estado = estado;
        }else
            throw new IllegalArgumentException("estado no valido : ["+estado+"]");
    }

    public int getValorTotal(){
        return calcularValorFinal();
    }

    public abstract int calcularValorFinal();

    public void generarCodigo(){
        if(codigo == null && id > 0){
            codigo = String.format("DIG-%03d",id);
        }
    }

    public abstract String getTipo();
}
