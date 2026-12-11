//Thanakon Konkham 680610756
public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
        System.out.println(validPt.getDetails(currentYear));
        System.out.println(" \n");

        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.println(" \n");

        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear));
        System.out.println(" \n");

        currentYear = 2026;
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.println("Blood Group: " + patient.getBloodGroup());
        System.out.println("Phone Number: " + patient.getPhoneNumber());
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println(" \n");

        Patient defaultPt = new Patient();
        System.out.println(defaultPt.getDetails(currentYear));
    }
}
