
public class Arrays {
    public  static void  main(String[] args) {
        int[] snacksEarned = {4, 7, 10};
        snacksEarned[0] = 5;
        System.out.println("Numbers on dogs " + snacksEarned.length );

for (int index = 0; index < snacksEarned.length; index++) {
    System.out.println("Dog " +  (index + 1) + " earned " + snacksEarned[index] + "snacks.");
}

int total = 0;
for (int count : snacksEarned) {
    total += count;
}
System.out.println("Total snacks earned: " + total);

// kordamine
int[] arvud = {1, 3, 2, 4};
int summa = 0;
for (int arv : arvud) {
    System.out.println("Arv: " + arv);
    summa += arv;
}
System.out.println("Summa: " + summa);

    }
}
