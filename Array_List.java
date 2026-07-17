// Array List why we Use : 
// We use array list bez in some ploblem we dont know the size of an array so we use array List for that ;
// We put tha value without caring about the size 

import java.util.*;

public class Array_List {

    public static void main(String args[]) {
        // ArrayList<Integer> list = new ArrayList<>(10);
        // list.add(10);
        // list.add(20);
        // list.add(10);
        // list.add(20);
        // list.add(10);
        // list.add(20);

        // System.out.println(list);
        // list.set(0, 100);
        // System.out.println(list);
        // list.remove(2);
        // System.out.print(list);

        /************************************************************ */
        // Take the input and print the array

        // Scanner sc = new Scanner(System.in);
        // for (int i = 0; i < 5; i++) {
        // list.add(sc.nextInt());
        // }
        // for (int i = 0; i < 5; i++) {
        // System.out.println(list.get(i));
        // }

        /********************************************************* */

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            list.add(new ArrayList<>(3)); // Create a sub array in original array
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                list.get(i).add(sc.nextInt()); // get(i)= access the first sub array and add the element
            }
        }
        System.out.print(list);

    }
}

/******************************************************** */
// list.add(10); // add
// list.get(0); // access
// list.set(0, 50); // update
// list.remove(0); // delete
// list.size(); // size
// list.contains(10); // true/false
// list.clear(); // remove all