

public class recursion {
    private  void function(int count  ){
        
        if(count==4){
            return;
        }
        System.out.println(count);
        
        function(count+1);
    }
    public static void main(String[] args) {
        
        recursion myobj=new recursion();
        myobj.function(0);

        
    }
    
}
