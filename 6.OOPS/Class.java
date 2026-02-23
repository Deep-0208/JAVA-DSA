public class Class {
        public static void main(String[] args) {
            Pen p1 = new Pen();
            p1.color = "red";
            p1.type = "Gel";
            p1.write();
            System.out.println(p1.color);
            System.out.println(p1.type);

        }
    }   


    class Pen{
        String color;
        String type;

        void write(){
            System.out.println("Writing Something...");
        }
}
