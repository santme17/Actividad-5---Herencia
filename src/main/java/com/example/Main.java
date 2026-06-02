package main.java.com.example;
import java.util.ArrayList;


public class Main {
    public static void main (String[] args) {

        CamionDeReparto camion = new CamionDeReparto("CAM-001", 80.0, 5.0, true);
        
        BuqueCarga buque = new BuqueCarga("BUQ-777", 100.0, 500.0, 50);

        camion.setCombustible(-20);
        
        System.out.println("Valor actual del combustible en el camión: " + camion.getCombustible());

        camion.setCombustible(50.0);


        System.out.println("Demostración de Polimorfismo");
        
        ArrayList<Transporte> flota = new ArrayList<>();
        
        flota.add(camion);
        flota.add(buque);
        
        System.out.println("Estado inicial antes del viaje:");
        System.out.println("Combustible Camión: " + camion.getCombustible() + "%");
        System.out.println("Combustible Buque: " + buque.getCombustible() + "%");
        System.out.println("\nPoniendo a viajar la flota 100km.");

        for (int i = 0; i < flota.size(); i++) {
            // Obtenemos el transporte en la posición 'i' y lo hacemos viajar
            Transporte t = flota.get(i);
            t.Viajar(100);
        }

        System.out.println("\nEstado final después del viaje de 100km:");
        System.out.println(" - Combustible final Camión: " + camion.getCombustible() + "%");
        System.out.println(" - Combustible final Buque: " + buque.getCombustible() + "%");
    }
}
