package main.java.com.example;

public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    public void setTieneRefrigeracion(boolean tieneRefrigeracion) {
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    public boolean getTieneRefrigeracion() {
        return tieneRefrigeracion;
    }

    @Override
    public void Viajar(int distancia){
        double combustibleGastado;

        if (tieneRefrigeracion){
            combustibleGastado = (distancia/10.0)*2;
            setCombustible(getCombustible() - combustibleGastado);
        }
        else{
            combustibleGastado = distancia/10.0;
            setCombustible(getCombustible() - combustibleGastado);
        }
    }







    



}
