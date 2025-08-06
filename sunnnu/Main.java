import java.util.ArrayList;

class Stack {
    ArrayList<Integer> list;
    int top;

    Stack() {
        list = new ArrayList<>();
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(int ele) {
        list.add(ele);
        top++;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int popele = list.remove(top);
        top--;
        return popele;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("stack is empty");
        }
        System.out.println("stack elements");
        for (int i = top; i >= 0; i--) {
            System.out.println(list.get(i));
        }

    }
}

public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        stack.pop();
        stack.display();

    }
}
