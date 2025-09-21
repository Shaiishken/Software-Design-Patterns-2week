public class LuxuryPartsFactory implements PartsFactory {
    @Override
    public String engine(){
        return "V8 Hybrid"; }

    @Override
    public String wheels(){
        return "21 inch Alloy"; }

    @Override
    public String color(){
        return "Black"; }

    @Override
    public String transmission(){
        return "Automatic"; }

    @Override
    public String fuelType(){
        return "Hybrid"; }

    @Override
    public int seats(){
        return 5; }
}
