package main.java.com.example;

public class BuqueCarga extends Transporte {
    private int cantidadContenedores;

    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    public void setCantidadContenedores(int cantidadContenedores) {
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarEnPuerto() {
        System.out.println("El transporte con el ID:" + getIdTransporte() + "esta listo para la descargar");
    }

    public void mostrarDatos(){

        System.out.println("Datos de informacion básica");
        System.out.println("ID:"+ getIdTransporte());
        System.out.println("Combustible:"+ getCombustible());
        System.out.println("Capacidad de carga:"+ getCapacidadCarga());
        System.out.println("Cantidad de contenedores:"+ getCantidadContenedores());

        double costoViaje = cantidadContenedores * 700;
        System.out.println("Costo de viaje: USD"+ costoViaje);
    }
    
    



    



}
