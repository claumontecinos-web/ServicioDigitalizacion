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
        this.codigo = codigo;
        this.descripcion = descripcion;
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
        this.estado = estado;
    }

    public int getValorTotal(){
        return calcularValor();
    }

    public abstract int calcularValor();
}
