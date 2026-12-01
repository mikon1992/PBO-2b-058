import java.util.ArrayList;

public class GenericStack<T> {

    private ArrayList<T> items = new ArrayList<T>();

    public void push(T item) {
        items.add(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new StackException("Underflow Error");
        }
        return items.remove(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public static class StackException extends RuntimeException {
        public StackException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        GenericStack<Integer> stack = new GenericStack<Integer>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        GenericStack<String> words = new GenericStack<String>();
        words.push("a");
        words.push("b");
        System.out.println(words.pop());
    }
}
