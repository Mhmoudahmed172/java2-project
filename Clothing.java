
public class Clothing extends Product implements Shippable {

    private String size; 

    public Clothing(String name, double basePrice, String size) {
        super(name, basePrice); 
        this.size = size;
    }

    @Override
    public double calculateFinalPrice() {
        double discount = getBasePrice() * 0.20; 
        return getBasePrice() - discount;
    }


    @Override
    public double calculateShippingCost() {
        return 5.0; 
    }

    @Override
    public void displayInfo(boolean showDiscount) {
        super.displayInfo(showDiscount); 
        System.out.println("Size         : " + size);
        System.out.println("Category     : Clothing (20% discount applied)");
    }
}
