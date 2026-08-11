public class Stack{ // LIFO
    int arr[]=new int[10];
    int top=0;

    public void push(int data){
       arr[top]= data;
       top++;
    }
    public int pop(){
        arr[top]=0;
        top--;
        return  arr[top];   
    }
    
    public void show(){
        for(int i=0;i<top;i++){
            System.out.println(arr[i]);
        }
    }
}