package lhm;

public class Medicine extends TreatmentItem {
    private final String tabletType;

    public Medicine(String code, double fee, String tabletType) {
        super(code, fee);
        this.tabletType = tabletType;
    }

    public String getTabletType() {
        return tabletType;
    }

    @Override
    public double calculateCost() {
        return getBaseFee() + 10;   // packaging fee
    }
}



