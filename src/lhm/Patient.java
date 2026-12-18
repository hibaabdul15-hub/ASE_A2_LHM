package lhm;

public class Patient extends Person {
    private final int age;
    private final InsurancePolicy policy;
    private boolean guardianConsent = false;

    public Patient(String name, int age, InsurancePolicy policy) {
        super(name);
        // BR1 (invariant): age must be between 0 and 120
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("BR1 broken: age must be 0 to 120");
        }
        this.age = age;
        this.policy = policy;
    }

    // BR10: a patient under 18 is eligible for the child patient route
    public boolean isChild() {
        return age < 18;
    }

    public String checkEligibility() {
        if (isChild()) {
            return getName() + " is under 18: eligible for child route, guardian consent needed";
        }
        return getName() + " is an adult: can agree to the cost";
    }

    public int getAge() {
        return age;
    }

    public InsurancePolicy getPolicy() {
        return policy;
    }

    public boolean isInsured() {
        return policy != null;
    }

    public boolean hasGuardianConsent() {
        return guardianConsent;
    }

    public void setGuardianConsent(boolean consent) {
        guardianConsent = consent;
    }

    @Override
    public String getRole() {
        return "Patient";
    }
}