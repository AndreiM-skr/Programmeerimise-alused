package Harjutused;
public class Harjutus4 {

    public static void main(String[] args) {
        boolean hasPass = true;
        String accessCode = "4242";

        int carsAdmitted = 0;

        if (hasPass) {
            if ("4242".equals(accessCode)) {
                carsAdmitted = 1;
                System.out.println("The garage gate opens!");
            } else if ("42".equals(accessCode)) {
                System.out.println("Please enter two more numbers.");
            } else {
                System.out.println("Incorrect garage code.");
            }
        } else {
            System.out.println("The driver needs a pass.");
        }
        System.out.println("Cars admitted: " + carsAdmitted);
    }
}
