/*public class recursion_2{
    private void function(int n){
        if (n==0){
            return;
        }
        System.out.println ("DVREDDY");
        function(n-1);

    }
    public static void main(String []arr){
        recursion_2 myobj= new recursion_2();
        myobj.function(5);

    }
}*/
// print linearly  from 1 to n;
public class recursion_2{
    private  void   function(int n){
        
        if(n==0){
             return;
        }     
       System.out.println(n);
       function(n-1);
    }
    public static void main(String[] args) {
        recursion_2 myobj= new recursion_2();
        myobj.function(10);
    }

}