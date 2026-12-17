//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    private boolean validateNameLength(String name) {
        return name.length() <= 30;
    }

    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;

        if (name != null && this.validateNameLength(name)) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }

        if (birthYear <= 2026) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 2000;
        }

        if (height >= 30.0 && height <= 300.0) {  //Average thai height
            this.height = height;
        } else {
            this.height = 160.0;
        }

        if (weight >= 0.5 && weight <= 500.0) {   //Average thai weight
            this.weight = weight;
        } else {
            this.weight = 60.0;
        }

        // blood group: A, B, AB, O (+ or - is optional)
        if (bloodGroup != null && bloodGroup.matches("(A|B|AB|O)[+-]?")) {
            this.bloodGroup = bloodGroup;
        } else {
            this.bloodGroup = "Unknown";
        }

        // phone number format: 123-456-7890
        if (phoneNumber != null && phoneNumber.matches("\\d{3}-\\d{3}-\\d{4}")) {
            this.phoneNumber = phoneNumber;
        } else {
            this.phoneNumber = "Unknown";
        }
    }

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    public Patient() {
        this(999, "Unknown", 2026, 160.0, 60.0);
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public double getAge(int currentYear) {
        return currentYear > 2000 ? currentYear - this.birthYear : -1;
    }

    public double getBMI() {
        // convert height from cm to m
        double heightInMeter = this.height / 100;
        return this.weight / (heightInMeter * heightInMeter);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + this.name
                + "\nPatient Age: " + this.getAge(currentYear)
                + "\nPatient Height (cm): " + this.height
                + "\nPatient Weight (kg): " + this.weight
                + "\nBlood Group: " + this.bloodGroup
                + "\nPhone Number: " + this.phoneNumber;
    }
}
