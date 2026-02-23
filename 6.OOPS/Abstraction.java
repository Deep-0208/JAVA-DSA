public class Abstraction {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.walk();
    }
}

// abstract class Animal{
//     Animal(){
//         System.out.println("Animal Class Is Called");
//     }
//     void eat(){
//         System.out.println("Eating");
//     }

//     abstract void walk();
// }

interface Animal{
    abstract void walk();
}

class Dog implements  Animal{
    Dog(){
        System.out.println("Dog Constructor is called");
    }

    @Override
    public void walk() {
        System.out.println("Dog is Walking....");
    }
    
}


// Both Together
/*
    abstract class Animal {
        abstract void sound();
        void breathe() {
            System.out.println("All animals breathe 🌬️");
        }
    }

    interface Pet {
        void play();
    }

    class Dog extends Animal implements Pet {
        void sound() {
            System.out.println("Dog barks 🐕");
        }
        public void play() {
            System.out.println("Dog loves to play 🎾");
        }
    }

*/