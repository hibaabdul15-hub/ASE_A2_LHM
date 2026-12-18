package lhm;

public class InsurancePolicy {
    private final String policyNo;
    private final String insurer;
    private final double surchargeRate;

    public InsurancePolicy(String policyNo, String insurer, double surchargeRate) {
        // BR3 (invariant): surcharge rate must be between 0 and 1
        if (surchargeRate < 0 || surchargeRate > 1) {
            throw new IllegalArgumentException("BR3 broken: surcharge rate must be 0 to 1");
        }
        this.policyNo = policyNo;
        this.insurer = insurer;
        this.surchargeRate = surchargeRate;
    }

    public String getPolicyNo() {
        return policyNo;
    }

    public String getInsurer() {
        return insurer;
    }

    public double getSurcharge(double amount) {
        return amount * surchargeRate;
    }
}