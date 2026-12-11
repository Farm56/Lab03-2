//Thanakon Konkham 680610756
public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup;
    private String phoneNumber;

    public Patient() {
        // if nothing is provided, id = 999, name is "Unknown", yob = 2006, use default height and weight
        this(999, "Unknown", 2006, 150, 60);
    }

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;
        if (birthYear <= 2026) // this year is 2026, no future child
            this.birthYear = birthYear;
        else
            this.birthYear = 2000; // assume that default birthyear is 2000
        if (30 <= height && height <= 300) // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160; // average Thai height
        if (0.5 <= weight && weight <= 500) // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60; // average Thai weight
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getAge(int currentYear) {
        if (currentYear > 2000) // assumption is that the system is used after 2000
            return currentYear - birthYear;
        return -1; // id below -1 will be marked "high attention"
    }

    public double getBMI() {
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                String.format("Patient BMI: %.2f", getBMI());
    }
}
