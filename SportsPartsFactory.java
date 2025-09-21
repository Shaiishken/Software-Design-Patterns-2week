public class SportsPartsFactory implements PartsFactory {

    @Override
    public String engine(){
        return "V12"; }

    @Override
    public String wheels(){
        return "19 inch Alloy"; }

    @Override
    public String color(){
        return "Red"; }

    @Override
    public String transmission(){
        return "Automatic"; }

    @Override
    public String fuelType(){
        return "Petrol"; }

    @Override
    public int seats(){
        return 2; }
}
