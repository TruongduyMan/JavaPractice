import java.util.ArrayDeque;
import java.util.Deque;

public class Stack {
    public static void main(String[] args) {
        Deque<String> stack = new ArrayDeque<>();
        stack.push("3da2s");
        stack.push("8j3j2");
        stack.push("0owe2d");

        System.out.println("Stack after pushes: " + stack);
        System.out.println("Top element (peek): " + stack.peek());
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Stack after pop: " + stack);
    }
}
