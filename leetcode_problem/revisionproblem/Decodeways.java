package revisionproblem;

public class Decodeways {
    public int myfunction(int arr, HashMap<char,Integer> key,int count, int index ){
        if( index == arr.length ){
            return 
        }

    }
    public int numDecodings(String s) {
        HashMap<char,Integer> key = new HashMap<>();
        int count_num=0;
        for(int i =0;i<27;i++){
            key.put(i,(char)('A'+i-1));
        }
        int[] arr = new int[s.length()];

        for (int i = 0; i < s.length(); i++) {
           arr[i] = str.charAt(i) - '0';
        } 
        myfunction(arr,key,count)

        
    }
public static void main(String[] args) {
    
}
}