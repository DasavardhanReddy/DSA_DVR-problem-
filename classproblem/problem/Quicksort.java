package problem;

public class Quicksort{

    private static  void rearrage(int []arr,int low,int high){
        if(low<high){
            int pi=position_rearrage(arr,low,high);
            rearrage(arr,low,pi-1);
            rearrage(arr,pi+1,high);
        }

    }
    private static  int  position_rearrage(int []arr,int low,int high){
        //we are  take the  pivot element
        int pivot=arr[high];
        int i=low-1;
        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            int temp=arr[i+1];
            arr[i+1]=arr[high];
            arr[high]=temp;
        }
        return i+1;
    }
    public static void main(String []arr){
        int arr1[]={10,2,3,12,45,1,3};
        rearrage(arr1,0,arr1.length-1);
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println("end");
        

    

    }
}
