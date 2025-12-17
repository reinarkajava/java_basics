package Week8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

class RegistrationPlate {
    private final String regCode;
    private final String country;

    public RegistrationPlate(String country, String regCode) {
        this.regCode = regCode;
        this.country = country;
    }

    @Override
    public String toString() {
        return country + " " + regCode;
    }

    // Exercise 9.1: Implementing equals and hashCode
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        RegistrationPlate other = (RegistrationPlate) obj;

        if (this.regCode == null || !this.regCode.equals(other.regCode)) {
            return false;
        }
        if (this.country == null || !this.country.equals(other.country)) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        if (this.regCode == null) {
            return this.country.hashCode();
        }
        // Combine hashCodes of the two fields
        return this.country.hashCode() + this.regCode.hashCode();
    }
}

// Exercise 9.2 & 9.3: VehicleRegister Class
class VehicleRegister {
    private HashMap<RegistrationPlate, String> owners;

    public VehicleRegister() {
        this.owners = new HashMap<RegistrationPlate, String>();
    }

    public boolean add(RegistrationPlate plate, String owner) {
        if (this.owners.containsKey(plate)) {
            return false;
        }
        this.owners.put(plate, owner);
        return true;
    }

    public String get(RegistrationPlate plate) {
        return this.owners.get(plate);
    }

    public boolean delete(RegistrationPlate plate) {
        if (this.owners.containsKey(plate)) {
            this.owners.remove(plate);
            return true;
        }
        return false;
    }

    public void printRegistrationPlates() {
        for (RegistrationPlate plate : this.owners.keySet()) {
            System.out.println(plate);
        }
    }

    public void printOwners() {
        // Use a HashSet to ensure each owner is printed only once
        HashSet<String> uniqueOwners = new HashSet<String>(this.owners.values());
        for (String owner : uniqueOwners) {
            System.out.println(owner);
        }
    }
}

// THE FILE MUST BE NAMED Register.java
public class Register {
    public static void main(String[] args) {
        RegistrationPlate reg1 = new RegistrationPlate("FI", "ABC-123");
        RegistrationPlate reg2 = new RegistrationPlate("FI", "UXE-465");
        RegistrationPlate reg3 = new RegistrationPlate("D", "B WQ-431");

        VehicleRegister register = new VehicleRegister();

        register.add(reg1, "Arto");
        register.add(reg2, "Arto"); // Arto has two cars
        register.add(reg3, "Jürgen");

        System.out.println("Plates:");
        register.printRegistrationPlates();

        System.out.println("\nOwners (should be unique):");
        register.printOwners();
        
        System.out.println("\nGetting owner for FI ABC-123:");
        System.out.println(register.get(new RegistrationPlate("FI", "ABC-123")));
    }
}