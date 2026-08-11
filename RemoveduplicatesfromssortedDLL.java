class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
class DoublyLinkedList {
    Node head;
    public void insert(int data) {
        Node newNode =new Node(data);
        if(head==null){
            head =newNode; 
        }
        else{
            Node temp=head;
            temp.next=newNode;
            newNode.prev=temp;
            temp=temp.next;
        }
    }// we are  add the element to teh linked list
    public void removeDuplicates(){
        if(head==null){
            return ;
        }
        Node temp=head;
        while(temp!=null){
            if(temp.next!=null && temp.data==temp.next.data){
                temp.next = temp.next.next;
                if(temp.next!=null){
                    temp.next.prev=temp;   
                }
            }
            else{
                temp=temp.next;
            }
        }
    } 
}
public class RemoveduplicatesfromssortedDLL{
    public static void main(String []args){
        DoublyLinkedList dll= new DoublyLinkedList();
        dll.insert(1);
        dll.insert(1);
        dll.insert(2);
        dll.insert(5);
        dll.insert(5);

        dll.removeDuplicates();
        Node temp=dll.head;
        while(temp!=null){
            System.out.println (temp.data);
            temp=temp.next;
        }
    }
}

