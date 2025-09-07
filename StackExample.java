import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("Java");
        stack.push("Kotlin");
        stack.push("Python");
        stack.push("C");
        stack.push("C++");
        System.out.println(stack.pop());

        //stack follow LIFO RULE means Last In First Out to aap dekh sakte hai jo last me entry huaa wo first me show kiya
    }
}
