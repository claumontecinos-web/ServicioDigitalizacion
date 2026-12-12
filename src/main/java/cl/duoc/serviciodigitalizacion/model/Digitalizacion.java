package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;
import java.util.Date;

public abstract class Digitalizacion {
    private int id;
    private String codigo;
    private String descripcion;
    private LocalDate fecha;
    private String estado;


    public Digitalizacion() {
    }

    public Digitalizacion(int id, String codigo, String descripcion, LocalDate fecha, String estado) {
        this.id = id;
        setCodigo(codigo);
        setDescripcion(descripcion);
        this.fecha = fecha;
        setEstado(estado);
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
        if(codigo.trim().isEmpty())
            throw new IllegalArgumentException("el codigo no puede estar vacio");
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
        if(estado.isEmpty())
            throw new IllegalArgumentException("seleccione un estado");
        this.estado = estado;
    }

    public int getValorTotal(){
        return calcularValor();
    }

    public abstract int calcularValor();
}
