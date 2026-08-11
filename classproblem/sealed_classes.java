/*  sealed class dasa{

}
 final class vardhan  extends dasa{

}
non-sealed class  reddy extends dasa{

}

 



public class sealed_classes{
    public static void main(String []arr){

    }
}
    */

///////////////////////////////////// RECORD CLASSES //////////////////////////////////////////

class Record_class{
    private int age;
    private String name;
    public void method(int age, String name ){
        this.age= age;
        this.name=name;
    }
    public int getage(){
        return age;
    }
    public String getString(){
        return name ;
    }
    @Override
    public boolean equals(Object obj2){
        if (this==obj2){
            return true;
        }
        if(obj2==null || getClass() !=obj2.getClass()){
            return false;
        }
        Record_class other= (Record_class) obj2;
        return this.age == other.age && this.name.equals(other.name);


    }

}
public class sealed_classes{
    public static void main(String []arr){
        Record_class obj=new Record_class();
        Record_class obj2=new Record_class();

        obj.method(18,"Reddy");
        obj2.method(18,"Reddy");
        System.out.println (obj.equals(obj2));
       


    }
}