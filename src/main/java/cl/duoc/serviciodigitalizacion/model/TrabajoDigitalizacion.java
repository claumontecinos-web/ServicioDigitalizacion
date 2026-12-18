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
        setCodigo(codigo);
        setDescripcion(descripcion);
        this.fecha = fecha;
        setEstado(estado);
        setNombreInstitucion(nombreInstitucion);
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
        if(codigo == null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("el codigo no puede estar vacio");
        }
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if(descripcion == null || descripcion.trim().isEmpty() )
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
        }else if(estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("el estado no puede estar vacio");
        }
        else
            throw new IllegalArgumentException("estado no valido ");
    }

    public String getNombreInstitucion() {
        return nombreInstitucion;
    }

    public void setNombreInstitucion(String nombreInstitucion) {
        if(nombreInstitucion == null || nombreInstitucion.trim().isEmpty()){
            throw new IllegalArgumentException("el nombre de la institucion no puede estar vacio");
        }
        this.nombreInstitucion = nombreInstitucion;
    }

    public int getPrecioFinal(){
        return calcularPrecioFinal();
    }

    public abstract int calcularPrecioFinal();

    public abstract String getTipo();
}
