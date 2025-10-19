package Test;

public class T1 {
    public static void main(String[] args) {
        Assignment<Integer> stack = new Assignment<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.show();
        System.out.println("Top element: " + stack.top());
        System.out.println("Popped: " + stack.pop());
        stack.show();
    }
}
