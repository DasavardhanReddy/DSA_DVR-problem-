
//  printing integer for the one to n;  AND n to 1 BY using the recursion  
/* 
public class print_integer {
    private static void  function(int N, int i){

        if(i==0){
            return;
        }
System.out.println(i);
        function(N,--i);
    }
    public static void main(String []arr){
        int N=4;
        int i=N;
        function(N,i);
    }
}
    */
   
/* 
   public class print_integer{
    private static int function(int N , int i,int sum){
        if(i==0){
            return sum;
        }
        sum=sum+i;
        return function(N,i-1,sum);
    }
    public static void main(String[] args) {
        System.out.println(function(4,4,0));
        
    }
   }


   */

   // same problem in the functional 
    public class print_integer{
    private static int function(int N){
        if(N==1){
            return 1;
        }
   
        return N*function(N-1);
    }
    public static void main(String[] args) {
        System.out.println(function(3));
        
    }
   }
