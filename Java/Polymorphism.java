/* */
public class Polymorphism {
    static class  Animal {
        public  String sound() {
            return "...";
        }
    }
    
    static  class  Cat extends Animal {
        @Override
        public  String sound() {
            return  "Meow!";
        } 
    }

    static  class  Dog extends Animal {
        @Override
        public  String sound() {
            return  "Woof!";
        }
    }
    public  static  void  main(String[] args) {
        Animal[] choir = {new Cat(), new Dog(), new Animal()};
        for (Animal animal : choir) {
            System.out.println(animal.sound());
        }

    }

}
