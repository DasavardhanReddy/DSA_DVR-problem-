
 import java.util.*;


   class Anagram{
    public  boolean  function(String a, String b){
      // we need to create the character array  by using the things like 
      // conver the string in to to lower
      String s1=a.toLowerCase();
      String s2= b.toLowerCase();

      int[] freq1 = new int[26];
      for(int i =0;i<s1.length();i++){
        // we are tring  to increase the value for every character
        freq1[s1.charAt(i)-'a']=freq1[s1.charAt(i)-'a']+1;
      }

      
      int[] freq2 = new int[26];
      for(int i =0;i<s2.length();i++){
        // we are tring  to increase the value for every character
        freq2[s2.charAt(i)-'a']=freq2[s2.charAt(i)-'a']+1;
      }
    
       if(Arrays.equals(freq1,freq2)){
        return true;
       }
      
       return false;
       

      }
  }
public class ValidAnagram{
    public static void main(String [] args){
      Scanner myobj= new Scanner(System.in);
      String a= myobj.nextLine();
      String b= myobj.nextLine();
      Anagram obj= new Anagram();
     System.out.println( obj.function(a,b));
    }

 }
