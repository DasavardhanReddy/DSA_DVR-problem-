package revisionproblem;

import java.util.*;

public class subset1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2};
        HashSet<List<Integer>> subsets = new HashSet<>();
        subsets.add(new ArrayList<>()); 
        for (int num : arr) {

            int size = subsets.size();

            for (int i = 0; i < size; i++) {

                List<Integer> current = new ArrayList<>(subsets.add(arr[i]));

                current.add(num);

                subsets.add(current);
            }
        }

        System.out.println(subsets);
    }
}