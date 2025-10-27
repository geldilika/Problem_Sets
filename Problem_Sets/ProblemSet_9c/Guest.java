package ProblemSet_9c;

import java.util.ArrayList;
import java.util.List;

public class Guest implements IGuest{
    private String forename;
    private String surname;
    private String address;
    private String telephone;
    private List<Charge> charges;

    public Guest(String forename, String surname, String address, String telephone) {
        this.forename = forename;
        this.surname = surname;
        this.address = address;
        this.telephone = telephone;
        this.charges = new ArrayList<>();
    }

    public String getForename() {
        return forename;
    }

    public void setForename(String forename) {
        this.forename = forename;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public void addCharge(Service s, double c){
        Charge charge = new Charge(c, s);
        charges.add(charge);
    }

    public double calculateTotalChargeWithoutVAT(){
        double total = 0;
        for (int i = 0; i < charges.size(); i++) {
            total += charges.get(i).getCharge();
        }
        return total;
    }

    public double calculateVATChargeAtRate(VATRate r){
        double totalVAT = 0;
        for (int i = 0; i < charges.size(); i++) {
            if (charges.get(i).getService().getVatRate() == r) {
                totalVAT += charges.get(i).calculateVAT();
            }
        }
        return totalVAT;
    }

    public double calculateTotalChargeIncVat(){
        double total = 0;
        for (int i = 0; i < VATRate.values().length; i++) {
            // Sum up the VAT for each VAT rate directly
            total += calculateVATChargeAtRate(VATRate.values()[i]);
        }
        return total + calculateTotalChargeWithoutVAT();
    }

    public String toString(){
        return forename + " " + surname + ", " + address + ", " + telephone;
    }

}
