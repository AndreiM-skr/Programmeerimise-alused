package Harjutused;
public class Harjutus5 {

    public static void main(String[] args) {
        String command = "lights";

        switch (command) {
            case "park":
                System.out.println("The car parks.");
                break;
            case "horn":
                System.out.println("The horn sounds.");
                break;
            case "lights":
            case "headlights":
                System.out.println("The headlights switch on.");
                break;
            default:
                System.out.println("Unknown car command!");
        }
    }
}

