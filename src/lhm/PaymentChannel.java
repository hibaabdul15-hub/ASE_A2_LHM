package lhm;

// Implementor side of the Bridge
public interface PaymentChannel {
    double applySurcharges(double amount);
    void pay(double amount);
}





