
public class VehicleType {

    public VehicleType(String brand, String color, String model) {
        this.brand = brand;
        this.color = color;
        this.model = model;
    }

    private String brand;
    private String color;
    private String model;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getKey(){
        return brand+"-"+color+"-"+model;
    }
}
