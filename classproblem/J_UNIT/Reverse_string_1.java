package J_UNIT;

public class Reverse_string_1 {
    public static void main(String []arr){
        String ori="java";
       String reversed=reversed_string(ori);
       System.out.println(ori);
       System.out.println(reversed);


    }
    private static String  reversed_string(String ori){
        char[] string_array=ori.toCharArray();
        int left=0;
        int right=ori.length()-1;
        while(left<right){
            char temp=string_array[left];
            string_array[left]=string_array[right];
            string_array[right]=temp;
            left++;
            right--;

        }
        return new String(string_array);




    }
}
