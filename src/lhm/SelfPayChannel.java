package lhm;

public class SelfPayChannel implements PaymentChannel {

    @Override
    public double applySurcharges(double amount) {
        System.out.println("  [SelfPayChannel] No surcharge. Patient pays directly.");
        return amount;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("  [SelfPayChannel] Patient paid %.2f%n", amount);
    }
}



