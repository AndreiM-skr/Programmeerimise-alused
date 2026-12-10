/* OOP - objektorienteeritud programeerimine*/

public class OOP {
    
    static class Kitten {
       private final String name;
       private int snacksEaten;

       Kitten(String name) {
        this.name = name;
       }
       void eatSnack() {
       snacksEaten++; 
       }
       String report() {
        return "Snacks eaten by " + name + ": " + snacksEaten; 
       }

    }
    static class Keeper {

        void feed(Kitten kitten) {
            kitten.eatSnack();
            System.out.println(kitten.report());
        }
    }

    public static void main(String[] args) {
        Keeper keeper = new Keeper();
        Kitten miso = new Kitten("Miso");
        Kitten sushi = new Kitten("Sushi");
        keeper.feed(miso);
        keeper.feed(miso);
        keeper.feed(sushi);
    }
}
