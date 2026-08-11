
public class count_good_number {
    public long countGoodNumbers(long n) {
    
        if(n == 0){
            return 1;
        }

        long even = (n + 1) / 2;   
        long odd = n / 2;       

        long  number = (long)(Math.pow(5, even) * Math.pow(4, odd));

        return number;
    
        
    }


public static void main(String []arr){
    count_good_number value= new count_good_number();
    System.out.println(value.countGoodNumbers(50));

    
}
}