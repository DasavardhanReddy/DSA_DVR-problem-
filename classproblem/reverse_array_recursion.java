
public class reverse_array_recursion {
    private  static void function(int[] n,int i, int j){
        if(i==j){
            return;
        }
        int temp=n[i];
        n[i]=n[j];
        n[j]=temp;
        function(n,i+1,j-1);

    }
    public static void main(String []arr){
        int n[]={1,2,3,4,5};
        int  i=0;
        int j=n.length-1;
        function(n,i,j);
        //print array
        for(int num : n){
            System.out.print(num + " ");


    }
    
}
}
