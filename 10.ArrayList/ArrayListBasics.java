import java.util.*;

public class ArrayListBasics { 
    public static void swap(ArrayList <Integer> list ,int idx1 ,int idx2) {
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }
    public static void main(String[] args) {

        ArrayList <ArrayList<Integer>> mainList= new ArrayList<>();

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(6);
        list2.add(7);
        list2.add(8);
        list2.add(9);
        list2.add(10);

        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(11);
        list3.add(12);
        list3.add(13);
        list3.add(14);
        list3.add(15);

        mainList.add(list);
        mainList.add(list2);
        mainList.add(list3);

        for (int i = 0; i < mainList.size(); i++) {
            ArrayList <Integer> currList= mainList.get(i);
            for (int j = 0; j < currList.size(); j++) {
                System.out.print(currList.get(j) + " ");
            }
            System.out.println();
        }

        // for (int i = 0; i <= 10; i++) {
        //     list.add(i);
        // }
        // System.out.println(list);
        //reverse list
        // for(int i=list.size()-1 ; i>=0 ; i--){
        //     System.out.print(list.get(i) + " ");
        // }

        //find max
        // int max = Integer.MIN_VALUE;
        // for (Integer num : list) {
        //     max = Math.max(num, max);
        // }
        // System.out.println(max);

        //swap 2 values
        // int temp = list.set(1, 4);
        // int idx1 = list.set(4, 1);
        // int idx2 = temp;
        // swap(list, 1, 4);
        // System.out.println(list);

        //sorting
        // Collections.sort(list);
        // System.out.println("Sorted List In Ascending Order : " + list);
        //soring in descending order
        // Collections.sort(list , Collections.reverseOrder());
        // System.out.println("Sorted List In Descnding Order : " + list);

        //multi-diemensional array

    }
}
