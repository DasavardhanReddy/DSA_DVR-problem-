public class MergeSort {
    private static void divided_array(int arr[],int low,  int high){
        if(low<high){
            int mid=(low+high)/2;
            divided_array(arr,low,mid);
            divided_array(arr,mid+1,high);
            merge(arr,low,high,mid);
        }
    }
    private static void merge(int arr[],int low,int high, int mid){
        int l1=mid+1-low;
        int l2=high-mid;
        int n1[] =new int[l1];
        int n2[]=new  int[l2];
        for(int i=0;i<l1;i++){
            n1[i]=arr[low+i];
        }
        for(int i=0;i<l2;i++){
            n2[i]=arr[mid+1+i];
        }
        int i=0;
        int j=0; 
        int k=low;                              // k=1,2,3
        while(i<l1&& j<l2){                    // k=1,2,3,9;
            if(n1[i]<n2[j]){
            arr[k]=n1[i];
            i++;
            }
            else{
                arr[k]=n2[j];       
                j++;
            }
        
        k++;
        }
        while(i<l1){
            arr[k]=n1[i];
            i++;
            k++;

        }
        while(j<l2){
            arr[k]=n2[j];
            j++;
            k++;

        }



    }
    public static void main(String[] args) {
        int arr[]={3,5,1,4,2,2,2};
         divided_array(arr,0,arr.length-1);

         for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");

         }
         System.out.println("" );
    }
    

    
}
