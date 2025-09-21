public class Car {
    private int id;
    private String model;


    private String engine;
    private String wheels;
    private String color;
    private String transmission;
    private String fuelType;
    private int seats;


    public void setId(int id) { this.id = id; }
    public void setModel(String model) { this.model = model; }
    public void setEngine(String engine) { this.engine = engine; }
    public void setWheels(String wheels) { this.wheels = wheels; }
    public void setColor(String color) { this.color = color; }
    public void setTransmission(String transmission) { this.transmission = transmission; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }
    public void setSeats(int seats) { this.seats = seats; }

    @Override
    public String toString() {
        return "Car { " +
                "ID=" + id +
                ", Model='" + model + '\'' +
                ", Engine='" + engine + '\'' +
                ", Wheels='" + wheels + '\'' +
                ", Color='" + color + '\'' +
                ", Transmission='" + transmission + '\'' +
                ", FuelType='" + fuelType + '\'' +
                ", Seats=" + seats +
                " }";
    }
}
