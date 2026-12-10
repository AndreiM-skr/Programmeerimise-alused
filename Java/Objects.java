/*klassid, objektid, valjad, meetodod, konstruktorid */
public class Objects {

    static class Cat {
        final String name;
        int snacks;

        Cat(String name, int snacks) {
            this.name = name;
            this.snacks = snacks;
        }

        void eatSnack() {
if (snacks > 0) {
    snacks--;
}
        }
        String report() {
            return "Snacks left for " + name + ": " + snacks;
        }
        String greet() {
    return "Hello from " + name + "!";
    }
}
    public static void main(String[] args) {
        
        Cat miso = new Cat("Miso", 3);
        Cat sushi = new Cat("Sushi", 5);
        miso.eatSnack();
        sushi.eatSnack();
        sushi.eatSnack();
        System.out.println(miso.report());
        System.out.println(sushi.report());
        System.out.println(miso.greet());
        System.out.println(sushi.greet());
    }
    }


