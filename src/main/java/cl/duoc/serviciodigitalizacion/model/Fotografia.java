package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;


public class Fotografia extends TrabajoDigitalizacion implements IValorizable{

    private int canImagenes;
    private String resolucion;
    private boolean AColor;


    public Fotografia(int id, String codigo, String descripcion, LocalDate fecha, String estado, int canImagenes, String resolucion, boolean AColor) {
        super(id, codigo, descripcion, fecha, estado);
        setCanImagenes(canImagenes);
        this.resolucion = resolucion;
        this.AColor = AColor;
    }

    public int getCanImagenes() {
        return canImagenes;
    }

    public void setCanImagenes(int canImagenes) {
        if(canImagenes < 1 || canImagenes > 500){
            throw new IllegalArgumentException("la cantidad de imagenes debe ser un numero entero de 1 a 500");
        }
        this.canImagenes = canImagenes;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        if(resolucion.equals("300") || resolucion.equals("600") || resolucion.equals("1200")){
            this.resolucion = resolucion;
        }
        throw new IllegalArgumentException("resolucion no valida");
    }

    public boolean isAColor() {
        return AColor;
    }

    public void setAColor(boolean AColor) {
        this.AColor = AColor;
    }

    @Override
    public int calcularValor(){
        int total = 0;
        if(resolucion.equals("300")){
            total += canImagenes*300;
        }else if(resolucion.equals("600")){
            total += canImagenes*500;
        }else if(resolucion.equals("1200")){
            total += canImagenes*800;
        }
        if(isAColor())
            total += 100*canImagenes;

        return total;
    }

    @Override
    public int calcularValorFinal(){
        return  (int) (calcularValor()+IVA*calcularValor());
    }

    @Override
    public  String getTipo(){
        return "Fotografia";
    };
}
