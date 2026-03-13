
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner lector=new Scanner(System.in);
        ArrayList<Vehicle> vehicles=new ArrayList<>();
        VehicleFactory vehicleFactory=new VehicleFactory();


        //se crean 10 millones de vehiculos que tienen en comun marca, color y modelo
        System.out.println("Creando 10 millones de vehiculos");
        for(int i=0;i<10000000;i++){
            Vehicle v=new Vehicle("GBN 056", 50, 3, 4, "Renault", "White", "Sandero");
            vehicles.add(v);
        }

        vehicleFactory.printFlyWeights();


        System.out.println("Total de flyWeights creados: "+vehicleFactory.getTotalFlyWeights()); //solo es 1 porque todos tienen la misma key

        
        //el bucle tiene como proposito dejar el programa activo para mirar el consumo de memoria Ram y ver que aunque son muchos 
        //los vehiculos creados, estos no ocupan mas de 800 Mb, sin el patron esta cantidad aumentaria considerablemente
        boolean flag=true;
        while(flag){
            System.out.println("Presiona s para salir");
            String rta=lector.next();
            if(rta.equals("s")){
                flag=false;
            }

        }
    
    }
}
