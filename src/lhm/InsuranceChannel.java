package lhm;

public class InsuranceChannel implements PaymentChannel {
    private final InsurancePolicy policy;

    public InsuranceChannel(InsurancePolicy policy) {
        this.policy = policy;
    }

    @Override
    public double applySurcharges(double amount) {
        double surcharge = policy.getSurcharge(amount);
        System.out.printf("  [InsuranceChannel] Surcharge added: %.2f%n", surcharge);
        return amount + surcharge;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("  [InsuranceChannel] %s paid %.2f%n", policy.getInsurer(), amount);
    }
}




