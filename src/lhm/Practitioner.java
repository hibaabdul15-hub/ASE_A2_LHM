package lhm;

public class Practitioner extends Person {
    private boolean available;

    public Practitioner(String name, boolean available) {
        super(name);
        this.available = available;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String getRole() {
        return "Practitioner";
    }
}