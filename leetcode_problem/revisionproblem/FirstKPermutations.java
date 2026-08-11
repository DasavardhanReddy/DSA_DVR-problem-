package revisionproblem;
import java.util.*;
//  In this question we need to fing only the k number of the permutation 
class solution{
    public void repermute(int[] arr , int k, int index,List<List<Integer>> ans){
        if(index==arr.length){
            // stored the elements inside it;
            List<Integer> keyelement=  new ArrayList<>();
            for(int i =0;i<arr.length;i++){
                keyelement.add(arr[i]);
            }
            if(ans.size()<=k){
                ans.add(new ArrayList<>(keyelement));
            }
        }
            for(int i=index;i<arr.length;i++){
                swap(arr,i,index);
                repermute(arr,k,index+1,ans);
                swap(arr,i,index);
            }
        } 
    private void swap(int []arr, int i,int index){
        int temp = arr[i];
        arr[i]=arr[index];
        arr[index]= temp;
    }
    
    public  List<List<Integer>> permutation(int []arr,int k){
        List<List<Integer>> ans = new ArrayList<>();
          repermute(arr,k,0,ans);
          return ans;
    }

}

public class FirstKPermutations {
    public static void main(String[] arr){
        // where are call  the new class 
        int array[]={1,2,3};
        int k=2;
        solution myobj= new solution();
        System.out.println(myobj.permutation(array,k));


    }
    
}
