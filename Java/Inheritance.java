/*Pärimine*/
public class Inheritance {
    
static class Dog {
    private  final String name;

    Dog(String name) {
this.name = name;
    }
     public  String getName() {
        return  name;
     }

    public  void  rest() {
        System.out.println(name + " is resting.");
    }
}

static  class  Corgi extends Dog {

    Corgi(String name) {
        super(name);
    }
    public void herdSlippers() {
        System.out.println(getName() + "is herding slippers.");
    }
}   

static class Poodle extends Dog {

    Poodle(String name) {
        super(name);
    }

    public void bark() {
        System.out.println("Bark! Bark!");
    }
}

public  static  void  main(String[] args) {
    Corgi pippin = new  Corgi("Pippin");
    pippin.rest();
    pippin.herdSlippers();

    Poodle bella = new Poodle("Bella");
    bella.rest();
    bella.bark();
}
}
