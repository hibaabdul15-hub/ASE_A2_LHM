package lhm;

public class StandardCourseBilling extends TreatmentBilling {

    public StandardCourseBilling(TreatmentCourse course, PaymentChannel channel) {
        super(course, channel);
    }

    @Override
    public double calculateTotal() {
        return course.estimateCost();
    }
}




