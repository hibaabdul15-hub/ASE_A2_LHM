package lhm;

public class ExternalCourseBilling extends TreatmentBilling {

    public ExternalCourseBilling(TreatmentCourse course, PaymentChannel channel) {
        super(course, channel);
    }

    @Override
    public double calculateTotal() {
        return course.estimateCost() + 200;   // other hospital charge
    }
}


