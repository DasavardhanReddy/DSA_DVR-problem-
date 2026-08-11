class  Solution{
    public int sortArray(int a[],int n,int l,int r){
        int sum=0;
        for(int i=l;i<n;i++){
            for(int j=r;j<n;j++){
                if(a[i]*a[j]>sum){
                    sum=a[i]*a[j];
                }
                else{
                   return sortArray(a[],n,i+1,j)
                }
                
            }
        }
        return sum;

    }
}

public class merge_and_sort_array_rec {
    public static void main(String arr[]){
        int a[]={2,3,-2,4};
        int n=4;

        Solution obj =new Solution();
        System.out.println(obj.sortArray(a, n,0,1));

    }
    
}







public class Solution {
    public int numSteps(String s) {
        int s = 0;
        int c = 0;
        for (int i = s.length() - 1; i > 0; i--) {
            int bit = (s.charAt(i) - '0') + c;

            if (bit % 2 == 0) {
            
                s+= 1;
            } else {
               
                s += 2;
                c = 1;
            }
        }

        
        return  s+ c;
    }
}