
public class CountSub {
    static int count=0;

    public static void function(int[] count, int index, int[] arr, int n, int tar, int sum) {

        if (index == n) {
            if (sum == tar) {
                count[0]++;
            }
            return;
        }

        // Pick
        function(count, index + 1, arr, n, tar, sum + arr[index]);

        // Not Pick
        function(count, index + 1, arr, n, tar, sum);
    }

    public static void main(String[] args) {

        int arr[] = {1, 2, 1};
        int target = 2;
        int[] count = {0};

        function(count, 0, arr, arr.length, target, 0);

        System.out.println(count[0]);
    }
}