package revisionproblem;

import java.util.*;

class myclass {

    public static boolean powtwo(int n) {
        if (n == 1) {
            return true;
        }
        if (n <= 0 || n % 2 != 0) {
            return false;
        }
        return powtwo(n / 2); // This now works perfectly!
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
   
        System.out.println(myclass.powtwo(n)); 
        
        scanner.close();
    }
}