/*Kapseldamine*/

public class encapsulation {

    static class  DogTreatBowl {
        private final int capacity; //kapseldatud
        private int snacksCount;

        DogTreatBowl(int capacity) {
            if (capacity < 1) {
                throw new  IllegalArgumentException("Capacity must be greater than zero.");

            }
            this.capacity = capacity;
        }
    public boolean addTreats(int count) {
        if (count < 1 || count > capacity - snacksCount) {

        }
        snacksCount +=count;
        return true;
    }
    public  int getTreatCount() {
        return  snacksCount;
    }

    public boolean takeTreats() {
    if (snacksCount < 1) {
        return false;
    }
    snacksCount--;
    return true;
}
        
    }

    public  static void main(String[] args) {
       DogTreatBowl  bowl = new DogTreatBowl(5);
       System.out.println("Add 3 dog treats: " + bowl.addTreats(3));
       System.out.println("Added 4 dog treats: " + bowl.addTreats(4));
       System.out.println("Added 4 dog treats: " + bowl.addTreats(-4));
       System.out.println("Current treat count: " + bowl.getTreatCount());
       System.out.println("Take treat: " + bowl.takeTreats());
       System.out.println("Take treat: " + bowl.takeTreats());
       System.out.println("Take treat: " + bowl.takeTreats());
       System.out.println("Take treat: " + bowl.takeTreats());
       System.out.println("Current treat count: " + bowl.getTreatCount());
    }
}
