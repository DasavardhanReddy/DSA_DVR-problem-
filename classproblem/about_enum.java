enum laptap{
    Macbook(2000),xps(2400),surface(2500), hp(1200);
     private int price;
   
    private  laptap(int price){
        this.price=price;
    }
    public void  set_value(int price){
        this.price= price;

    }
    public int getprice(){
        return price;
    }
}


public class about_enum {
    
    public static void main(String  []arr){
        laptap obj=laptap.Macbook;
        System.out.println(obj+" "+obj.getprice());

    }
}
