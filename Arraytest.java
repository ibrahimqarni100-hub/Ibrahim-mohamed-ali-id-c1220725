import java.util.Arrays;
import java.util.EmptyStackException;

public class StackProgram {
    public static void main(String[] args) {
        // Create a stack of integers
        NumberStack<Integer> myStack = new NumberStack<>();

        // Add elements
        myStack.addItem(100);
        myStack.addItem(200);
        myStack.addItem(300);

        // Show the stack
        myStack.showItems();

        // Read top element
        System.out.println("Top element (peek): " + myStack.readTop());

        // Remove top element
        System.out.println("Removed element: " + myStack.removeItem());

        // Show after removing one
        myStack.showItems();

        // Add more elements
        myStack.addItem(40);
        myStack.addItem(50);

        // Show final stack
        myStack.showItems();

        // Show size
        System.out.println("Current stack size: " + myStack.getCount());

        // Check if empty
        System.out.println("Is the stack empty? " + myStack.isStackEmpty());
    }
}

class NumberStack<T> {
    private static final int DEFAULT_SIZE = 3;
    private int topIndex;
    private T[] dataArray;

    // Default constructor
    NumberStack() {
        this(DEFAULT_SIZE);
    }

    // Constructor with initial size
    NumberStack(int initialSize) {
        topIndex = 0;
        dataArray = (T[]) (new Object[initialSize]);
    }

    // Return size
    public int getCount() {
        return topIndex;
    }

    // Add item (push)
    public void addItem(T value) {
        if (getCount() == dataArray.length)
            expandSize();
        dataArray[topIndex] = value;
        topIndex++;
    }

    // Remove item (pop)
    public T removeItem() {
        if (isStackEmpty())
            throw new EmptyStackException();
        T removed = dataArray[--topIndex];
        dataArray[topIndex] = null;
        return removed;
    }

    // Read top item (peek)
    public T readTop() {
        if (isStackEmpty())
            throw new EmptyStackException();
        return dataArray[topIndex - 1];
    }

    // Check empty
    public boolean isStackEmpty() {
        return topIndex == 0;
    }

    // Expand capacity
    private void expandSize() {
        dataArray = Arrays.copyOf(dataArray, dataArray.length * 2);
    }

    // Show all elements
    public void showItems() {
        if (isStackEmpty())
            throw new EmptyStackException();
        System.out.println("Stack elements:");
        for (int i = 0; i < topIndex; i++)
            System.out.print(dataArray[i] + " ");
        System.out.println();
    }
}
