public class LinkedList {
    Node head;
    Node head2;
    
    public   void insert(int data){
            Node node=new Node();
            node.data=data;
            node.next=null;
            if(head==null){
             head=node;
        }
        
        else{
            Node temp=head;
            while(temp.next !=null){
                temp=temp.next;
            }
            temp.next=node;

        }

    }
    public  void show(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public void insertAtFirst(int data){
   
         Node node = new Node();
         node.data=data;
        node.next =null;
        if(head2==null){
            head2=node;
        }
        else{
            node.next=head2;
            head2=node;
        }
    }
    public void showTwo(){
       Node temp =head2;
        while(temp!=null){
            System.out.print(temp.data+" ->");
            temp=temp.next;

        }
        System.out.println("null");
    }
}