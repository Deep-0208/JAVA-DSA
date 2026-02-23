class Student {
    private String name;   // private variable
    private int age;

    // Setter → used to update private data
    public void setName(String n) {
        name = n;
    }

    public void setAge(int a) {
        if (a > 0)
            age = a;
    }

    // Getter → used to read private data
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

public class Getter_Setter {
    public static void main(String args[]) {
        Student s1 = new Student();

        s1.setName("Lucifer");
        s1.setAge(20);

        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
    }
}
