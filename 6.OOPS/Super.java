public class Super {
    public static void main(String[] args) {
        
    }
}

// 1️⃣ Access parent variable

/*
    class Animal {
        String color = "white";
    }

    class Dog extends Animal {
        String color = "black";

        void printColor() {
            System.out.println(super.color); // parent variable
        }
    }

 */

//  2️⃣ Access parent method

/*
    class Animal {
        void eat() {
            System.out.println("Eating...");
        }
    }

    class Dog extends Animal {
        void eat() {
            System.out.println("Eating bread...");
        }

        void callParentEat() {
            super.eat(); // calls parent method
        }
    }

 */

//  3️⃣ Call parent constructor

/*
 class Animal {
    Animal() {
        System.out.println("Animal constructor");
    }
}

class Dog extends Animal {
    Dog() {
        super(); // calls parent constructor
        System.out.println("Dog constructor");
    }
}

 */