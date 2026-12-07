public class loops {
    public  static  void  main(String[] args) {
for (int i = 1; i <= 5; i++) {
    System.out.println("puppy obstacle course, lap: " + i);
}
for (int basket = 1; basket <=6; basket++) {
    if (basket == 3) {
        continue;
    }
    if (basket == 5) {
        break;
    }
    System.out.println("Checked dog toy basket: " + basket);
    }

    int snacksLeft = 2;
    while (snacksLeft > 0) {
        System.out.println("Puppy snack time! Snacks left: " + snacksLeft);
        snacksLeft--;
    }

    int minimumChecks = 0;
    int checksDone = 0;
    do{
        System.out.println("Checking the puppy club card");
        checksDone++;
     } while (checksDone < minimumChecks);
              
     //kordamine
     for (int jump = 1; jump <= 4; jump++) {
    if (jump == 2) {
        continue; // jätab hüppe number 2 vahele
    }
    System.out.println("Puppy performed jump number " + jump);
}
    }
    }

