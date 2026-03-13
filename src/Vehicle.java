import java.util.Arrays;

public class Vehicle {

    private String licensePlat;
    private float speed;
    private float[] currentPosition;
    private VehicleType vehicleType;

    public Vehicle(String licensePlat, float speed, float positionx, float positiony, String brand, String color, String model) {
        this.licensePlat = licensePlat;
        this.speed = speed;
        this.currentPosition=new float[2];
        this.currentPosition[0]=positionx;
        this.currentPosition[1]=positiony;
        this.vehicleType=VehicleFactory.getVehicleType(brand,color,model); // se le pasan los atributos intrinsecos para que use la funcion 
        //y verifique si ya hay un vehiculo con estas caracteristicas para que lo devuelva, si no lo crea 
    }

    public String getLicensePlat() {
        return licensePlat;
    }

    public void setLicensePlat(String licensePlat) {
        this.licensePlat = licensePlat;
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public float[] getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(float[] currentPosition) {
        this.currentPosition = currentPosition;
    }

    @Override
    public String toString() {
        return "Vehicle [licensePlat=" + licensePlat + ", speed=" + speed + ", currentPosition="
                + Arrays.toString(currentPosition) + " brand= "+vehicleType.getBrand()+
                 ", color= "+vehicleType.getColor()+", model= "+vehicleType.getModel()+"]";
    }
}
