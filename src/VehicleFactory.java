
import java.util.HashMap;
import java.util.Map;


public class VehicleFactory {
    private static HashMap<String,VehicleType> flyweights=new HashMap<>();

    public static VehicleType getVehicleType(String brand,String color,String model){
        String key=brand+"-"+color+"-"+"model";

        if(!flyweights.containsKey(key)){
            flyweights.put(key, new VehicleType(brand,color,model));  //si no existe previamnete se crea un vehiculo con esta key y se guarda
        }
        return flyweights.get(key); // si ya esta creado un vehiculo con esas caracterisitcas intrinsecas se devuelve
        
    }

    public static int getTotalFlyWeights() {
        return flyweights.size();
    }

    public static void printFlyWeights() {
        System.out.println("\n--- Flyweights en memoria (" + flyweights.size() + ") ---");
        for (Map.Entry<String, VehicleType> entry : flyweights.entrySet()) {
            System.out.println("  " + entry.getKey());
        }
    }
}
