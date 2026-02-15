// 156_3W6_A ***************************
package project;

public class Invoice implements Calculator {

    private double totalPrice;
    private boolean workInclinic;

    public Invoice() {
        this(0.0, false);
    }

    public Invoice(double totalPrice, boolean workInclinic) {
        this.totalPrice = totalPrice;
        this.workInclinic = workInclinic;

    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public boolean isWorkInclinic() {
        return workInclinic;
    }

    public void setWorkInclinic(boolean workInclinic) {
        this.workInclinic = workInclinic;
    }

    @Override
    public double disPrice(double totalPrice, boolean workInclinic) {
        if (workInclinic == true) {
            return (totalPrice - (totalPrice * DISCOUNT));
        } else {
            return totalPrice;
        }
    }

    public void printPrice(int choice) {
        if (choice == 1) {
            System.out.println("Price of Tooth Removal: 300 SAR");
        } else if (choice == 2) {
            System.out.println("Price of Filling: 300 SAR");
        } else if (choice == 3) {
            System.out.println("Price of Braces: 5500 SAR");
        } else {
            System.out.println("Invalid choice");
        }
    }

    public double thePrice(int choice) {
        if (choice == 1) {
            return 300;
        } else if (choice == 2) {
            return 300;
        } else if (choice == 3) {
            return 5500;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return String.format("The total price: %.2f SAR", totalPrice);

    }
}
