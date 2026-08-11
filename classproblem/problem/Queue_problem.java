
package problem;

import java.util.*;

public class Queue_problem {
    public static void main(String []arr){
        Queue<Integer> new_value= new LinkedList<Integer>();
        Queue<Integer> priorit_Queue= new PriorityQueue<Integer> (); 
        new_value.add(10);
         new_value.add(1);
          new_value.add(102);
           new_value.add(10344);

           priorit_Queue.add(12);
           priorit_Queue.add(1);
           priorit_Queue.add(17);
           priorit_Queue.add(07);
           System.out.println(new_value.peek());
           System.out.println(priorit_Queue.peek());

    } 
}
