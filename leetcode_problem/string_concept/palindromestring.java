package string_concept;
import java.util.*;
 class Solution{
    public boolean myfunction(String  s){
          String d= s.toLowerCase();
        StringBuilder  s2=new StringBuilder();
        StringBuilder s3= new StringBuilder();
        char arr[]=new char[d.length()];
        int k=0;
        for(int  i=0;i<s.length();i++){
            if(d.charAt(i)<=122 && d.charAt(i)>=97){
                arr[k]=d.charAt(i);
            s2.append(d.charAt(i));
            k++;
        }
    }
    int j=0;
    char [] newarr=new char[k];
        for(int i=k-1;i>=0;i--){
            newarr[j]=arr[i];  
            s3.append(newarr[j]);
            j++;
        }
       return s2.toString().equals(s3.toString());

}
 }

public class palindromestring {
    public static void main(String[] args) {
    Scanner myobj=new Scanner(System.in);
    // take a new string 
    String s = "A man, a plan, a canal: Panama";
        Solution obj=new Solution();
         System.out.println(obj.myfunction(s));
    }
    
}
