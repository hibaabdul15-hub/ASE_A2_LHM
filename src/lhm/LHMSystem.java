package lhm;

import java.util.ArrayList;
import java.util.List;

public class LHMSystem {
    private final List<Practitioner> practitioners = new ArrayList<>();
    private final List<TreatmentCourse> courses = new ArrayList<>();
    private int nextId = 1;

    public void addPractitioner(Practitioner p) {
        practitioners.add(p);
    }

    public TreatmentCourse createTreatmentCourse(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }
        TreatmentCourse c = new TreatmentCourse(nextId++, patient);
        courses.add(c);
        System.out.println("Course " + c.getId() + " created for " + patient.getName());
        return c;
    }

    public void allocatePractitioner(TreatmentCourse c) {
        for (Practitioner p : practitioners) {
            if (p.isAvailable()) {
                c.setPractitioner(p);
                System.out.println("Practitioner allocated: " + p.getName());
                return;
            }
        }
        throw new IllegalStateException("No practitioner available");
    }

    public double estimateCost(TreatmentCourse c) {
        double cost = c.estimateCost();
        System.out.printf("Estimate for course %d: %.2f%n", c.getId(), cost);
        return cost;
    }

    public void obtainCostAgreement(TreatmentCourse c, boolean agreed) {
        Patient p = c.getPatient();
        // BR5 (pre): a child needs guardian consent (navigation c.patient.age)
        if (p.isChild() && !p.hasGuardianConsent()) {
            throw new IllegalStateException("BR5 broken: under 18 needs guardian consent");
        }
        if (agreed) {
            c.setCostAgreed(true);
            c.activate();
            System.out.println("Patient agreed. Status: " + c.getStatus());
        } else {
            c.cancel();
            System.out.println("Patient rejected. Status: " + c.getStatus());
        }
        // BR7 (post): agreed means ACTIVE, rejected means CANCELLED
        String expected = agreed ? "ACTIVE" : "CANCELLED";
        if (!c.getStatus().equals(expected)) {
            throw new IllegalStateException("BR7 broken: wrong status");
        }
    }

    public TreatmentBilling createBilling(TreatmentCourse c, String type) {
        Patient p = c.getPatient();
        // BR8 (post): insured patient gets InsuranceChannel, others SelfPayChannel
        PaymentChannel channel;
        if (p.isInsured()) {
            channel = new InsuranceChannel(p.getPolicy());
        } else {
            channel = new SelfPayChannel();
        }
        if (type.equals("EXTERNAL")) {
            return new ExternalCourseBilling(c, channel);
        } else if (type.equals("RESTART")) {
            return new RestartCourseBilling(c, channel);
        }
        return new StandardCourseBilling(c, channel);
    }

    public int getCourseCount() {
        return courses.size();
    }
}