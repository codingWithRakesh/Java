package Collection;

import java.util.ArrayList;
import java.util.List;

public class ArrayCollection {
    public static void main(String[] args) {

        List<Integer> arr = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();

        arr.add(34);
        arr.add(89);
        arr.add(67);

        arr2.add(61);
        arr2.add(56);
        arr2.add(34);

        System.out.println(arr.get(0));
        arr.set(1,100);
        arr.add(2,90);

        // Print elements safely
        for (Integer x : arr) {
            System.out.println(x);
        }

        // Keep common elements only
        arr.retainAll(arr2);
        System.out.println(arr); // [34]

        // Remove value safely
        arr.remove(Integer.valueOf(34));
        System.out.println(arr); // []
    }
}
