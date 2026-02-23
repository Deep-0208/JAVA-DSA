import java.util.LinkedList;
public class ll_in_jcf{
    public static void main(String[] args) {
        // create
        LinkedList<Integer> ll = new LinkedList<>();
        
        // add
        ll.addLast(3);
        ll.addFirst(1);
        ll.addFirst(2);
        
        // ll.remove(2);
        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll);
    }
}