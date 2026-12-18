package cl.duoc.serviciodigitalizacion.model;

import java.time.LocalDate;

import static java.lang.Math.round;


public class Fotografia extends TrabajoDigitalizacion implements IValorizable{

    private int canImagenes;
    private String resolucion;
    private boolean AColor;

    public Fotografia() {
    }

    public Fotografia(int id, String codigo, String descripcion, LocalDate fecha, String estado, String nombreInstitucion, int canImagenes, String resolucion, boolean AColor) {
        super(id, codigo, descripcion, fecha, estado, nombreInstitucion);
        setCanImagenes(canImagenes);
        setResolucion(resolucion);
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
        if(resolucion == null || resolucion.trim().isEmpty()){
            throw new IllegalArgumentException( "resolucion vacio");
        }
        else if(resolucion.equals("300") || resolucion.equals("600") || resolucion.equals("1200")){
            this.resolucion = resolucion;
        }else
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
    public int calcularPrecioFinal(){
        return  (int) round((calcularValor()+IVA*calcularValor()));
    }

    @Override
    public  String getTipo(){
        return "Fotografia";
    };
}
