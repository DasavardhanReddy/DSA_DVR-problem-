
public class Runner{
    
    public static void main(String[] args) {
       LinkedList list= new LinkedList();
       list.insert(50);
       list.insert(20);
       list.insert(30);
       list.insert(10);


       list.show();
       
       list.insertAtFirst(50);
       list.insertAtFirst(20);
       list.insertAtFirst(30);
       list.insertAtFirst(10);
       list.insertAtFirst(5);

       

       list.showTwo();
       

    } 
}