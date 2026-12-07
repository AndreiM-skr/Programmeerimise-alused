public class ConditionsSwitsh {
    public static  void  main(String[] args) {
        String command = "sit";

        switch (command) {
            case "sit":
                System.out.println("Sit, please!");
                break;
        case "fetch":
        System.out.println("Fetch the ball!");
                break;
                default:
                    System.out.println("Unknown command.");
        }
     
        int roomNumber = 2;
        switch (roomNumber) {
            case 1:
            case 2:
                System.out.println("Kitchen room");    
                break;
        case 3:
            System.out.println("Living room");
                break;
                default:
                System.out.println("Unknown room");
        }
    //Java 14+
    String message = switch (command) {
        case "sit" -> "Sit, please!";
        case "fetch" -> "Fetch the ball!";
        default -> "Unknown command.";
        };
        System.out.println(message);


/*Loo String */
String activity = "sleep";
switch (activity) {
    case "eat":
        System.out.println("Time to eat!");
        break;
    case "play":
        System.out.println("Let's play!");
        break;
    case "sleep":
        System.out.println("Time to sleep!");
        break;
    default:
        System.out.println("Unknown activity.");
}
    }
}