public class Electronics extends Product implements Shippable {

    private int warrantyPeriod; 

    public Electronics(String name, double basePrice, int warrantyPeriod) {
        super(name, basePrice); 
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    public double calculateFinalPrice() {
        double discount = getBasePrice() * 0.10; 
        return getBasePrice() - discount; 
    }

    @Override
    public double calculateShippingCost() {
        return 15.0; 
    }


    @Override
    public void displayInfo(boolean showDiscount) {        //polymorphism
        super.displayInfo(showDiscount); 
        System.out.println("Warranty     : " + warrantyPeriod + " months");
        System.out.println("Category     : Electronics (10% discount applied)");
    }
}
