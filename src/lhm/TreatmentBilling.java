package lhm;

// Abstraction side of the Bridge
public abstract class TreatmentBilling {
    protected final TreatmentCourse course;
    protected final PaymentChannel channel;   // the bridge

    public TreatmentBilling(TreatmentCourse course, PaymentChannel channel) {
        this.course = course;
        this.channel = channel;
    }

    public abstract double calculateTotal();

    public double bill() {
        System.out.println("Billing with " + getClass().getSimpleName()
                + " + " + channel.getClass().getSimpleName());
        double total = calculateTotal();
        System.out.printf("  Course total: %.2f%n", total);
        double finalAmount = channel.applySurcharges(total);
        channel.pay(finalAmount);
        return finalAmount;
    }
}