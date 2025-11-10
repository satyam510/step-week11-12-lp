import java.util.*;

class StackList {
    private ArrayList<Integer> items = new ArrayList<>();

    public void push(int item) {
        items.add(item);
    }

    public Integer pop() {
        if (!isEmpty()) {
            return items.remove(items.size() - 1);
        }
        return null;
    }

    public Integer peek() {
        if (!isEmpty()) {
            return items.get(items.size() - 1);
        }
        return null;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void display() {
        System.out.println("Stack: " + items);
    }

    public static void main(String[] args) {
        StackList s = new StackList();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Top: " + s.peek());
        System.out.println("Popped: " + s.pop());
        System.out.println("Empty: " + s.isEmpty());
        s.display();
    }
}
