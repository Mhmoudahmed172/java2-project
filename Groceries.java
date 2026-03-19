public class Groceries extends Product {

    private String expirationDate; 

    
    public Groceries(String name, double basePrice, String expirationDate) {
        super(name, basePrice); // استدعاء مُنشئ الكلاس الأب
        this.expirationDate = expirationDate;
    }

  
    @Override
    public double calculateFinalPrice() {
        double tax = getBasePrice() * 0.05; 
        return getBasePrice() + tax;   
    }

    @Override
    public void displayInfo(boolean showDiscount) {
        super.displayInfo(showDiscount);     
        System.out.println("Expiry Date  : " + expirationDate);
        System.out.println("Category     : Groceries (5% tax applied)");
    }
}
