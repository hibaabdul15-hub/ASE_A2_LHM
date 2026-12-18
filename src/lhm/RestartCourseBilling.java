package lhm;

public class RestartCourseBilling extends TreatmentBilling {

    public RestartCourseBilling(TreatmentCourse course, PaymentChannel channel) {
        super(course, channel);
    }

    @Override
    public double calculateTotal() {
        return course.estimateCost() + 50;    // restart fee
    }
}


