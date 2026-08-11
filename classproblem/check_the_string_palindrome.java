public class check_the_string_palindrome {
     private static  Boolean function(String s, int i,int j){
        
      if(i>=j){
        return true;
      }
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
          
        
        return function(s,i+1,j-1);
     }
public static void main (String []arr){
    String s="madam";
    int s_n = s.length()-1;
        int i=0;
        int j=s_n;
        System.out.println(function(s,i,j));

}
}
