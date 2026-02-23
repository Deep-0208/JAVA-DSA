

public class Constructors {
    
    public static void main(String[] args) {


    }
}

//it is call constructor
 /*
    class Student{
        String name;
        int age;
        Student(){
            System.out.println("Constructoe is called");
        }
    }
 */

// ----1.Defult Constructor----

// it is call defult constructor
 /*
    class Student{
        String name;
        int age;
    }
  */


//  2.Parameterized Constructor : You can pass arguments to initailize value.

 /*
    class Student{
        String name;
        int age;

        Student(String name , int age){
            this.name = name;
            this.age = age;
        }

        void display(){
            System.out.println("Name :" + name);
            System.out.println("Age :" + age);
        }
    }
 */

// 3.Copy Constructor: Used to copy data form one object to another object
 /*
    class Student{
        String name;
        int age;

        Student(String name , int age){
            this.name = name;
            this.age = age;
        }
        
        //copy constructor->
        Student(Student s2){
            this.name = s2.name;
            this.age = s2.age;

        }
        void display(){
            System.out.println("Name :" + name);
            System.out.println("Age :" + age);
        }    
    }
 */

//  Shallow Copy

 /*
🔹 Idea
  →Only the reference (memory address) is copied.
  →Both objects point to the same data in memory.
  →If one object changes the data → the other also changes.
 
  🔹EX:
    class Student {
        String name;
        int marks[];
        
        Student(String name, int marks[]) {
            this.name = name;
            this.marks = marks; // reference copied
        }
    }

    public class Main {
        public static void main(String args[]) {
            int arr[] = {90, 80, 70};
            Student s1 = new Student("Lucifer", arr);

            // Shallow copy (same array reference)
            Student s2 = new Student(s1.name, s1.marks);

            s1.marks[0] = 100; // changing s1’s marks

            System.out.println(s1.marks[0]); // 100
            System.out.println(s2.marks[0]); // 100 (also changed)
        }
    }

🧾 Explanation:
Both s1 and s2 share the same marks[] array in memory.
→ So changes in one affect the other.
*/



// Deep Copy
/*
🔹 Idea

 →Copies actual data, not just reference.
 →Creates a new object/array with the same values.
 →Changes in one object don’t affect the other.

 🔹 Example
    class Student {
        String name;
        int marks[];

        Student(String name, int marks[]) {
            this.name = name;
            // Deep copy → creating new array
            this.marks = new int[marks.length];
            for (int i = 0; i < marks.length; i++) {
                this.marks[i] = marks[i];
            }
        }
    }

    public class Main {
        public static void main(String args[]) {
            int arr[] = {90, 80, 70};
            Student s1 = new Student("Lucifer", arr);

            // Deep copy
            Student s2 = new Student(s1.name, s1.marks);

            s1.marks[0] = 100;

            System.out.println(s1.marks[0]); // 100
            System.out.println(s2.marks[0]); // 90 (unchanged)
        }
    }
🧾 Explanation:
Now s2 has its own copy of marks[], so any change in s1 does not affect it.
 */



//  Constructor Overloading

/*

    class Geeks {
        
        // constructor with one argument
        Geeks(String name)
        {
            System.out.println("Constructor with one "
                            + "argument - String: " + name);
        }

        // constructor with two arguments
        Geeks(String name, int age)
        {

            System.out.println(
                "Constructor with two arguments: "
                + " String and Integer: " + name + " " + age);
        }

        // Constructor with one argument but with different
        // type than previous
        Geeks(long id)
        {
            System.out.println(
                "Constructor with one argument: "
                + "Long: " + id);
        }
    }

    class GFG {
        public static void main(String[] args)
        {
            // Creating the objects of the class named 'Geek'
            // by passing different arguments

            // Invoke the constructor with one argument of
            // type 'String'.
            Geeks geek2 = new Geeks("Sweta");

            // Invoke the constructor with two arguments
            Geeks geek3 = new Geeks("Amiya", 28);

            // Invoke the constructor with one argument of
            // type 'Long'.
            Geeks geek4 = new Geeks(325614567);
        }
    }
 */