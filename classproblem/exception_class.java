public class exception_class{
    public static void main(String []arr){
        int i=0;
        int j=0;
        try{
            j=12/i;
            //System.out.println(j);


        }
        catch(Exception e){
            System.out.println("something went  mistake"+ e);
        }
        System.out.println(j);
        System.out.println("is the best way to pratice");


    }
    
}