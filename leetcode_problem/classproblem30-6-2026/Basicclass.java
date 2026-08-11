import java.util.*;

public class Basicclass {

    public void myfunction(int a) {
        if (a == 1) {
            return;
        }

        System.out.println("this is my first"+ a);
        myfunction(a - 1);
        System.out.println("this is my second"+a);
        myfunction(a - 1);
    }

    public static void main(String[] args) {
        Scanner myobj = new Scanner(System.in);
        int a = myobj.nextInt();

        Basicclass obj = new Basicclass();
        obj.myfunction(a);
    }
}