/*objekti andmeid ja metodeid*/

public class Interfaces {

    interface TrickPerformer {
    void  performTrick();
    }

    interface Fetcher {
        void  fetch();
    }
        static  class  Dog implements TrickPerformer, Fetcher {
            @Override
            public  void  performTrick() {
                System.out.println("Dog performs a trick!");
            }

            @Override
            public  void  fetch() {
                System.out.println("Dog fetcher the ball!");
            }
        }
        static  class  Cat implements TrickPerformer {
            @Override
            public  void  performTrick() {
                System.out.println("Cat performs a trick!");        
            }

        }
        static  void  showTrick(TrickPerformer performer) {
            performer.performTrick();
            }

    public  static  void  main(String[] args) {
            Dog dog = new Dog();
                showTrick(dog);
                showTrick(new Cat());
                dog.fetch();
        }
}
