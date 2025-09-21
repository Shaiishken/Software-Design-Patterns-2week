public class Main {
    public static void main(String[] args) {

        PartsFactory sportsParts = new SportsPartsFactory();
        PartsFactory luxuryParts = new LuxuryPartsFactory();


        CarFactory sportsCarFactory = new CarFactory(sportsParts);
        CarFactory luxuryCarFactory = new CarFactory(luxuryParts);

        Car sportsCar = sportsCarFactory.createCar(1, "Ferrari LaFerrari");
        Car luxuryCar = luxuryCarFactory.createCar(2, "Mercedes S-Class");

        System.out.println(sportsCar);
        System.out.println(luxuryCar);
    }
}
