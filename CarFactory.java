public class CarFactory {
    private final PartsFactory partsFactory;

    public CarFactory(PartsFactory partsFactory) {
        this.partsFactory = partsFactory;
    }

    public Car createCar(int id, String model) {
        Car car = new Car();
        car.setId(id);
        car.setModel(model);
        car.setEngine(partsFactory.engine());
        car.setWheels(partsFactory.wheels());
        car.setColor(partsFactory.color());
        car.setTransmission(partsFactory.transmission());
        car.setFuelType(partsFactory.fuelType());
        car.setSeats(partsFactory.seats());

        return car;
    }
}
