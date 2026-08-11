

class  A extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
           System.out.println("how are you");
        }
    }
}
class B extends  Thread{
    public void run(){
        for(int i=0;i<100;i++){
           System.out.println("hi");
        }
    }
}
public class threads_lear{
    public static void main (String []arr){
        A obj1=new A();
        B obj2=new B();
        obj1.start();
        obj2.start();



    }
}