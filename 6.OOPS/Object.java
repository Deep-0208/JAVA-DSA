public class Object {
    public static void main(String[] args) {
        Student s1  = new Student(); // Object 1
        s1.name = "deep";
        s1.age = 18;
        
        Student s2 = new Student(); // Object 2
        s2.name = "Lucifer";
        s2.age = 19;

        s1.printInfo();
        s2.printInfo();
    }
}

class Student {
    String name;
    int age;

    void printInfo(){
        System.out.println("Name :"  + name);
        System.out.println("Age :" + age);
        
    }
}