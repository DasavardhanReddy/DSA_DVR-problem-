import java.util.*;

public class permutation{
    private  static void  repermute(int[] array,int index, List<List<Integer>> ans){
        if(index==array.length){
            // create the list inside the to store the  element in it ;
            List<Integer> keyList= new ArrayList<>();

            for(int i=0;i<array.length;i++){
                keyList.add(array[i]);
            }
            ans.add(new ArrayList<>(keyList));
            return;

        }
        for(int i=index;i<array.length;i++){
            swap(array,i,index);
            repermute(array,index+1,ans);
            swap(array,i,index);
        }
          
    }
    private static void swap(int[] array,int i,int j){
        int temp= array[i];
        array[i]=array[j];
        array[j]=temp;
    }

    public static void main(String[] args) {
        int array[]={1,2,3};
        
        List<List<Integer>> ans= new ArrayList<>();
           repermute(array, 0, ans);
           
           System.out.println(ans);
           System.out.println(ans.size());
        
    }
   
}