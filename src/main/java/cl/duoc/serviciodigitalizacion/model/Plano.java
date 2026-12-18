package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;

public class Plano extends TrabajoDigitalizacion implements IValorizable{

    private int cantLaminas;
    private String formato;

    public Plano() {
    }

    public Plano(int id, String codigo, String descripcion, LocalDate fecha, String estado, String nombreInstitucion, int cantLaminas, String formato) {
        super(id, codigo, descripcion, fecha, estado, nombreInstitucion);
        setCantLaminas(cantLaminas);
        setFormato(formato);
    }

    public int getCantLaminas() {
        return cantLaminas;
    }

    public void setCantLaminas(int cantLaminas) {
        if(cantLaminas < 1 || cantLaminas >500){
            throw new IllegalArgumentException("la cantidad de laminas debe ser de 1 a 500");
        }else
            this.cantLaminas = cantLaminas;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String  formato) {
        if(formato == null || formato.trim().isEmpty()){
            throw new IllegalArgumentException("formato no puede estar vacio");
        }
        else if(formato.equalsIgnoreCase("A2") || formato.equalsIgnoreCase("A1") || formato.equalsIgnoreCase("A0")){
            this.formato = formato;
        }else
            throw new IllegalArgumentException("formato no valido");
    }

    @Override
    public int calcularValor(){
        int total = 0;
        if(formato.equalsIgnoreCase("A2")){
            total += cantLaminas*3000;
        }else if (formato.equalsIgnoreCase("A1")){
            total += cantLaminas*4500;
        } else if (formato.equalsIgnoreCase("A0")) {
            total += cantLaminas*6000;
        }
        return total;
    }

    @Override
    public int calcularPrecioFinal(){
        return  (int) (calcularValor()+IVA*calcularValor());
    }

    @Override
    public  String getTipo(){
        return "Plano";
    }
}
