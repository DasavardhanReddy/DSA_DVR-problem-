import java.util.*;

class Reverse {

    public Stack<Integer> stack_value(Stack<Integer> n) {

        Stack<Integer> newstack = new Stack<>();

        while (!n.isEmpty()) {
            newstack.push(n.pop());
        }

        return newstack;
    }
}

public class reverse_stack {

    public static void main(String[] args) {

        Reverse obj = new Reverse();

        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);

        Stack<Integer> result = obj.stack_value(stack);

        System.out.println(result);   
    }
}