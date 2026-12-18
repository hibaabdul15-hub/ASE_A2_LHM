package lhm;

import java.util.ArrayList;
import java.util.List;

public class TreatmentCourse {
    private final int id;
    private final Patient patient;
    private Practitioner practitioner;
    private final List<TreatmentItem> items = new ArrayList<>();
    private String status = "REQUESTED";
    private boolean costAgreed = false;
    private int durationWeeks = 0;

    public TreatmentCourse(int id, Patient patient) {
        this.id = id;
        this.patient = patient;
    }

    public void addItem(TreatmentItem item) {
        int sizeBefore = items.size();          // like items@pre in OCL
        items.add(item);
        // BR9 (post): one more item than before
        if (items.size() != sizeBefore + 1) {
            throw new IllegalStateException("BR9 broken: item was not added");
        }
    }

    public double estimateCost() {
        // BR4 (pre): a course needs at least one item (1..*)
        if (items.isEmpty()) {
            throw new IllegalStateException("BR4 broken: course has no items");
        }
        double total = 0;
        for (TreatmentItem i : items) {
            total += i.calculateCost();         // polymorphism
        }
        return total;
    }

    public void activate() {
        // BR6 (pre): cost agreed and one contact practitioner
        if (!costAgreed || practitioner == null) {
            throw new IllegalStateException("BR6 broken: need agreement and practitioner");
        }
        status = "ACTIVE";
    }

    public void cancel() {
        status = "CANCELLED";
    }
    
    // the duration can be set or changed at any time
    public void updateDurationWeeks(int weeks) {
        if (weeks <= 0) {
            throw new IllegalArgumentException("Duration must be more than 0 weeks");
        }
        durationWeeks = weeks;
    }

    // only an active course can be completed
    public void complete() {
        if (!status.equals("ACTIVE")) {
            throw new IllegalStateException("Only an ACTIVE course can be completed");
        }
        status = "COMPLETED";
    }

    // a cancelled or completed course can be restarted (restart fee is in RestartCourseBilling)
    public void restart() {
        if (!status.equals("CANCELLED") && !status.equals("COMPLETED")) {
            throw new IllegalStateException("Only a CANCELLED or COMPLETED course can be restarted");
        }
        status = "ACTIVE";
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Practitioner getPractitioner() {
        return practitioner;
    }

    public void setPractitioner(Practitioner p) {
        practitioner = p;
    }

    public int getItemCount() {
        return items.size();
    }

    public String getStatus() {
        return status;
    }

    public void setCostAgreed(boolean agreed) {
        costAgreed = agreed;
    }
}