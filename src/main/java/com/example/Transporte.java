package main.java.com.example;
public class Transporte {
    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        this.combustible = combustible;
        this.capacidadCarga = capacidadCarga;
    }

    

    public String getIdTransporte() {
        return idTransporte;
    }



    public double getCombustible() {
        return combustible;
    }



    public double getCapacidadCarga() {
        return capacidadCarga;
    }



    public void setIdTransporte(String idTransporte) {
        this.idTransporte = idTransporte;
    }

    public void setCombustible(double nivel) {
        if (nivel < 0)
            {
                this.combustible = 0;
            }
            else if (nivel > 100)
            {
                this.combustible = 100;
            }
            else
            {
                this.combustible = nivel;
            }
    }

    public void setCapacidadCarga(double carga) {
        if (carga < 0){
            System.out.println("Error");
        }
        else{
            this.capacidadCarga = carga;
        }
    }

    public void Viajar(int distancia)
        {
            double combustibleGastado = distancia / 10.0;

            setCombustible(this.combustible - combustibleGastado);
        }

    

    

    

}
