package Harjutused;
public class Harjutus8 {
    static class Car {
        String name;
        int laps;

        Car(String name) {
            this.name = name;
        }

        void completeLap() {
            laps++;
        }

        void showLaps() {
            System.out.println(name + ": " + laps);
        }
    }

    public static void main(String[] args) {
        Car blueCar = new Car("Blue Coupe");
        Car redCar = new Car("Red Hatchback");
        Car greenCar = new Car("Green Sedan");
        blueCar.completeLap();
        blueCar.completeLap();
        redCar.completeLap();
        redCar.completeLap();
        blueCar.showLaps();
        redCar.showLaps();
        greenCar.showLaps();
    }
}
