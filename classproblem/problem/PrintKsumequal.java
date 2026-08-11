import java.util.ArrayList;

public class PrintKsumequal {

     boolean a=false;
    private static void function(ArrayList<Integer> keyArray, int index, int[] arr, int n, int tar, int sum) {
        if (index == n) {
            if (sum == tar && a!=true) {
                System.out.println(keyArray);
                a=true;
                }

            }
            return;
        }

        // Pick
        keyArray.add(arr[index]);
        sum += arr[index];
        function(keyArray, index + 1, arr, n, tar, sum);

        // Backtrack
        keyArray.remove(keyArray.size() - 1);
        sum -= arr[index];

        // Not Pick
        function(keyArray, index + 1, arr, n, tar, sum);
    }

    public static void main(String[] args) {
        int arr1[] = {1, 2, 1};
        int n = arr1.length;
        int target = 2;
         

        ArrayList<Integer> keyArrayList = new ArrayList<>();
        function(keyArrayList, 0, arr1, n, target, 2);
    }
}