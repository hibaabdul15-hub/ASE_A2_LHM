package lhm;

public class OclDemo {
    public static void main(String[] args) {
        LHMSystem sys = new LHMSystem();
        sys.addPractitioner(new Practitioner("Dr Ashad", true));
        Patient adult = new Patient("Hiba", 25, null);
        Patient child = new Patient("Ali", 12, null);

        // BR10: eligibility message (age < 18)
        System.out.println(adult.checkEligibility());
        System.out.println(child.checkEligibility());

        // BR1, BR2, BR3, BR4, BR5: each one should be blocked
        try {
            new Patient("Bad", -5, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked -> " + e.getMessage());
        }
        try {
            new Medicine("M0", -10, "Tablet");
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked -> " + e.getMessage());
        }
        try {
            new InsurancePolicy("P0", "AXA", 1.5);
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked -> " + e.getMessage());
        }
        TreatmentCourse empty = sys.createTreatmentCourse(adult);
        try {
            empty.estimateCost();
        } catch (IllegalStateException e) {
            System.out.println("Blocked -> " + e.getMessage());
        }
        TreatmentCourse c1 = sys.createTreatmentCourse(child);
        c1.addItem(new Prescription("RX01", 30));
        sys.allocatePractitioner(c1);
        try {
            sys.obtainCostAgreement(c1, true);
        } catch (IllegalStateException e) {
            System.out.println("Blocked -> " + e.getMessage());
        }
        // BR5 passes once guardian agrees
        child.setGuardianConsent(true);
        sys.obtainCostAgreement(c1, true);
        // BR6: cannot activate without agreement and practitioner
        TreatmentCourse c2 = sys.createTreatmentCourse(adult);
        try {
            c2.activate();
        } catch (IllegalStateException e) {
            System.out.println("Blocked -> " + e.getMessage());
        }
        // BR9: item count goes up by one
        c2.addItem(new Prescription("RX02", 50));
        System.out.println("BR9 passed: items now = " + c2.getItemCount());
        // BR7: patient rejects the cost, status becomes CANCELLED
        TreatmentCourse c3 = sys.createTreatmentCourse(adult);
        c3.addItem(new Prescription("RX03", 20));
        sys.allocatePractitioner(c3);
        sys.obtainCostAgreement(c3, false);
        // BR8: insured patient uses InsuranceChannel
        Patient omar = new Patient("Omar", 35,
                new InsurancePolicy("P100", "AXA", 0.10));
        TreatmentCourse c4 = sys.createTreatmentCourse(omar);
        c4.addItem(new Prescription("RX04", 100));
        sys.allocatePractitioner(c4);
        sys.obtainCostAgreement(c4, true);
        TreatmentBilling b = sys.createBilling(c4, "STANDARD");
        b.bill();
    }
}















