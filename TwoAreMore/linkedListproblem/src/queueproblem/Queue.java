package queueproblem;

public class Queue {
     int  arr[]=new int[5];
     
     int rear;

    public  void enqueue(int data){
    // int  arr[]=new int[5];
     arr[rear]=data;
    rear=rear+1;

    }
    // delete the front  element for the queue. when we call  the pop method 
    // we need to move the one element 
    public void show() {
    for(int i = 0; i < rear; i++) {
        System.out.print(arr[i] + " ");
    }
}   
}
