
public abstract class Product {

    private String name; 
    private double basePrice; //incapsulation 

    public Product(String name, double basePrice) {
        this.name = name;
        setBasePrice(basePrice);   
    }


    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.basePrice = basePrice;
    }

    public abstract double calculateFinalPrice(); 

    public void displayInfo() {
        System.out.println("-----------------------------");
        System.out.println("Product Name : " + getName()); //r
        System.out.println("Base Price   : $" + getBasePrice()); 
    }

    public void displayInfo(boolean showDiscount) {
        System.out.println("-----------------------------");
        System.out.println("Product Name : " + getName()); 
        System.out.println("Base Price   : $" + getBasePrice()); 

        if (showDiscount) {
            double finalPrice = calculateFinalPrice();
            System.out.println("Final Price  : $" + finalPrice);
        }
    }
}
