package lhm;

public class Main {
    public static void main(String[] args) {
        LHMSystem sys = new LHMSystem();
        sys.addPractitioner(new Practitioner("Dr Ashad", true));

        Patient hiba = new Patient("Hiba", 25, null);
        Patient fathima = new Patient("Fathima", 40,
                new InsurancePolicy("P100", "AXA", 0.10));

        System.out.println("== Scenario 1: Standard + SelfPay ==");
        TreatmentCourse c1 = runCourse(sys, hiba);
        sys.createBilling(c1, "STANDARD").bill();

        System.out.println("\n== Scenario 2: Restart + Insurance ==");
        TreatmentCourse c2 = runCourse(sys, fathima);
        sys.createBilling(c2, "RESTART").bill();

        System.out.println("\n== Scenario 3: External + Insurance ==");
        TreatmentCourse c3 = runCourse(sys, fathima);
        sys.createBilling(c3, "EXTERNAL").bill();
    }
    private static TreatmentCourse runCourse(LHMSystem sys, Patient p) {
        TreatmentCourse c = sys.createTreatmentCourse(p);
        sys.allocatePractitioner(c);
        c.addItem(new Operation("OP1", 1000, true));
        c.addItem(new Medicine("MED1", 80, "Tablet"));
        sys.estimateCost(c);
        sys.obtainCostAgreement(c, true);
        return c;
    }
}

