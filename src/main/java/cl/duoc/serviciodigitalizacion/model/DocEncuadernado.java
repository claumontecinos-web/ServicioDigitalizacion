package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;
import java.util.Date;

public class DocEncuadernado extends Digitalizacion {
    private int paginas;
    private String conservacion;

    public DocEncuadernado(int id, String codigo, String descripcion, LocalDate fecha, String estado, int paginas, String conservacion) {
        super(id, codigo, descripcion, fecha, estado);
        setPaginas(paginas);
        this.conservacion = conservacion;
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
        this.conservacion = conservacion;
    }
    @Override
    public int calcularValor(){
        int total = 0;
        total += paginas*150;
        if(conservacion.equals("Delicada")){
            total += 5000;
        }
        return total;

    }
}
