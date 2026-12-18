package lhm;

public class Operation extends TreatmentItem {
    private final boolean theatreNeeded;

    public Operation(String code, double fee, boolean theatreNeeded) {
        super(code, fee);
        this.theatreNeeded = theatreNeeded;
    }

    @Override
    public double calculateCost() {
        return getBaseFee() + (theatreNeeded ? 300 : 0);
    }
}