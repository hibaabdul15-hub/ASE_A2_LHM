package lhm;

public abstract class TreatmentItem {
    private final String itemCode;
    private final double baseFee;

    public TreatmentItem(String itemCode, double baseFee) {
        // BR2 (invariant): fee cannot be negative
        if (baseFee < 0) {
            throw new IllegalArgumentException("BR2 broken: fee cannot be negative");
        }
        this.itemCode = itemCode;
        this.baseFee = baseFee;
    }

    public String getItemCode() {
        return itemCode;
    }

    protected double getBaseFee() {
        return baseFee;
    }

    public abstract double calculateCost();
}





