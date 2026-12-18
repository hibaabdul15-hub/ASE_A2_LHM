package lhm;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LHMSystemTest {

    private LHMSystem sys;
    private Patient adult;
    private Patient child;
    private Patient insured;

    @Before
    public void setUp() {
        
        sys = new LHMSystem();
        sys.addPractitioner(new Practitioner("Dr Ashad", true));
        adult = new Patient("Hiba", 25, null);
        child = new Patient("Ali", 12, null);
        insured = new Patient("Omar", 35, new InsurancePolicy("P100", "AXA", 0.10));
    }

    @Test
    public void createCourseAddsOneCourse() {
        sys.createTreatmentCourse(adult);
        assertEquals(1, sys.getCourseCount());
    }

    @Test(expected = IllegalArgumentException.class)
    public void br1InvalidAgeRejected() {
        new Patient("Bad", -5, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void br2NegativeFeeRejected() {
        new Medicine("M0", -10, "Tablet");
    }

    @Test(expected = IllegalArgumentException.class)
    public void br3BadSurchargeRateRejected() {
        new InsurancePolicy("P0", "AXA", 1.5);
    }

    @Test(expected = IllegalStateException.class)
    public void br4EmptyCourseCannotBeCosted() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        c.estimateCost();
    }

    @Test
    public void polymorphicCostIsCorrect() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        c.addItem(new Operation("OP1", 1000, true));    // 1300
        c.addItem(new Medicine("MED1", 80, "Tablet"));  // 90
        Prescription rx = new Prescription("RX1", 40);
        rx.suspend();                                    // 0
        c.addItem(rx);
        assertEquals(1390.0, c.estimateCost(), 0.001);
    }

    @Test(expected = IllegalStateException.class)
    public void br5ChildWithoutConsentBlocked() {
        TreatmentCourse c = sys.createTreatmentCourse(child);
        c.addItem(new Prescription("RX1", 30));
        sys.allocatePractitioner(c);
        sys.obtainCostAgreement(c, true);
    }

    @Test
    public void br5ChildWithConsentActive() {
        child.setGuardianConsent(true);
        TreatmentCourse c = sys.createTreatmentCourse(child);
        c.addItem(new Prescription("RX1", 30));
        sys.allocatePractitioner(c);
        sys.obtainCostAgreement(c, true);
        assertEquals("ACTIVE", c.getStatus());
    }

    @Test(expected = IllegalStateException.class)
    public void br6CannotActivateWithoutAgreement() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        c.activate();
    }

    @Test
    public void br7RejectedCourseCancelled() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        c.addItem(new Prescription("RX1", 20));
        sys.allocatePractitioner(c);
        sys.obtainCostAgreement(c, false);
        assertEquals("CANCELLED", c.getStatus());
    }

    @Test
    public void br8InsuredUsesInsuranceChannel() {
        TreatmentCourse c = sys.createTreatmentCourse(insured);
        TreatmentBilling b = sys.createBilling(c, "STANDARD");
        assertTrue(b.channel instanceof InsuranceChannel);
    }

    @Test
    public void br8UninsuredUsesSelfPayChannel() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        TreatmentBilling b = sys.createBilling(c, "STANDARD");
        assertTrue(b.channel instanceof SelfPayChannel);
    }

    @Test
    public void br9AddItemIncreasesCountByOne() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        int before = c.getItemCount();
        c.addItem(new Prescription("RX1", 50));
        assertEquals(before + 1, c.getItemCount());
    }

    @Test
    public void br10UnderEighteenIsChild() {
        assertTrue(child.isChild());
        assertFalse(adult.isChild());
    }

    @Test
    public void bridgeRestartInsuranceTotal() {
        TreatmentCourse c = sys.createTreatmentCourse(insured);
        c.addItem(new Prescription("RX1", 100));
        sys.allocatePractitioner(c);
        sys.obtainCostAgreement(c, true);
        TreatmentBilling b = sys.createBilling(c, "RESTART");
        assertTrue(b instanceof RestartCourseBilling);
        assertEquals(165.0, b.bill(), 0.001);   // (100 + 50) + 10%
    }
    
    @Test
    public void updateDurationWeeksWorks() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        c.updateDurationWeeks(6);
        assertEquals(6, c.getDurationWeeks());
    }

    @Test(expected = IllegalArgumentException.class)
    public void zeroDurationRejected() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        c.updateDurationWeeks(0);
    }

    @Test
    public void completeThenRestart() {
        TreatmentCourse c = sys.createTreatmentCourse(adult);
        c.addItem(new Prescription("RX1", 20));
        sys.allocatePractitioner(c);
        sys.obtainCostAgreement(c, true);
        c.complete();
        assertEquals("COMPLETED", c.getStatus());
        c.restart();
        assertEquals("ACTIVE", c.getStatus());
    }
}