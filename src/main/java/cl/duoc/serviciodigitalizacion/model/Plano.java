package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;

public class Plano extends TrabajoDigitalizacion implements IValorizable{

    private int cantLaminas;
    private String formato;

    public Plano(int id, String codigo, String descripcion, LocalDate fecha, String estado, int cantLaminas, String formato) {
        super(id, codigo, descripcion, fecha, estado);
        this.cantLaminas = cantLaminas;
        this.formato = formato;
    }

    public int getCantLaminas() {
        return cantLaminas;
    }

    public void setCantLaminas(int cantLaminas) {
        this.cantLaminas = cantLaminas;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    @Override
    public int calcularValor(){
        int total = 0;
        if(formato.equals("A2")){
            total += cantLaminas*3000;
        }else if (formato.equals("A1")){
            total += cantLaminas*4500;
        } else if (formato.equals("A0")) {
            total += cantLaminas*6000;
        }
        return total;
    }
    @Override
    public int calcularValorFinal(){
        int valorFinal;
        return  valorFinal = (int) (calcularValor()+IVA*calcularValor());
    }

    @Override
    public  String getTipo(){
        return "Plano";
    };
}
