package lhm;

public class Prescription extends TreatmentItem {
    private boolean suspended = false;

    public Prescription(String code, double fee) {
        super(code, fee);
    }

    public void suspend() {
        suspended = true;
    }

    public boolean isSuspended() {
        return suspended;
    }

    @Override
    public double calculateCost() {
        return suspended ? 0 : getBaseFee();
    }
}




