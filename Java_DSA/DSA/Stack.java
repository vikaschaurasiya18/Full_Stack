package DSA;

class ArrayStack {

    int[] stack;
    int top;

    ArrayStack (int size) {
        stack = new int[size];
        top = -1;
    }

    void push(int data) {
        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }

        top++;

        stack[top] = data;
    }

    int pop() {
        if(top == -1) {
            System.out.println("Stack Overflow");
            return -1;
        }

        int value = stack[top];
        top--;
        return value;
    }

    int peek() {
        if(top == -1) {
            System.out.println("Stack Overflow");
            return -1;
        }
        return stack[top];
    }

    boolean isEmpty() {
        return top == -1;
    }
    void display() {
        for(int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
}

public class Stack {
    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(3);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println("Stack:");
        stack.display();
        System.out.println("Top element: " + stack.peek());
        System.out.println("Removed: " + stack.pop());
        System.out.println("After Pop:");
        stack.display();
    }
}
