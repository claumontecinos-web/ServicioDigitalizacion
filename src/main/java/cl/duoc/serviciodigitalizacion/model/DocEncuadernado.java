package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;

public class DocEncuadernado extends TrabajoDigitalizacion implements IValorizable{
    private int paginas;
    private String conservacion;

    public DocEncuadernado(int id, String codigo, String descripcion, LocalDate fecha, String estado, String nombreInstitucion, int paginas, String conservacion) {
        super(id, codigo, descripcion, fecha, estado, nombreInstitucion);
        setPaginas(paginas);
        setConservacion(conservacion);
    }

    public DocEncuadernado() {
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas < 1 || paginas > 500) {
            throw new IllegalArgumentException("el numero de paginas debe ser un numero entero de 1 a 500");
        }
        this.paginas = paginas;
    }
    public String getConservacion() {
        return conservacion;
    }

    public void setConservacion(String conservacion) {
        if(conservacion == null || conservacion.trim().isEmpty()){
            throw new IllegalArgumentException("conservacion vacio");
        }
        else if(conservacion.equalsIgnoreCase("Normal") || conservacion.equalsIgnoreCase("Delicada"))
            this.conservacion = conservacion;
        else
            throw new IllegalArgumentException("conservacion no valido");
    }
    @Override
    public int calcularValor(){
        int total = 0;
        total += paginas*150;
        if(conservacion.equalsIgnoreCase("Delicada")){
            total += 5000;
        }
        return total;
    }

    @Override
    public int calcularPrecioFinal(){
        return (int) (calcularValor()+IVA*calcularValor());
    }

    @Override
    public  String getTipo(){
        return "Documento";
    }
}
