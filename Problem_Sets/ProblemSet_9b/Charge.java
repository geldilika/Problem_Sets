package ProblemSet_9b;

public class Charge {
    private Service service;
    private double charge;

    public Charge(double charge, Service service) {
        if (charge <= 0) {
            throw new IllegalArgumentException("Charge amount must be positive.");
        }
        this.charge = charge;
        this.service = service;
    }

    public double getCharge(){
        return this.charge;
    }

    public Service getService(){
        return this.service;
    }

    public double calculateVAT(){
        return (charge * service.getVatRate().getRate()) / 100;
    }
}
