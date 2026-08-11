    class Solution {
    public int reverse(int x) {
        return helper(x, 0);
    }

    private int helper(int x, int rev) {
        if (x == 0) return rev;  // base case

        int digit = x % 10;

    //Integer.MAX_VALUE/10 every time we are elemenating the one digit for the max number and min number 
        if (rev > Integer.MAX_VALUE/10 || rev < Integer.MIN_VALUE/10) {
            return 0;
        }

        rev = rev * 10 + digit;
        return helper(x / 10, rev);

    }
}


public class reverse_integer {
    public static void main(String []arr){
        int value =1534236469;
        Solution obj =new Solution();
        int result=obj.reverse(value);
        System.out.println(result);

    }
}
