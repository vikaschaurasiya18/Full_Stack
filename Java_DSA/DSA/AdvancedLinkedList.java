package DSA;
class Node {
    int data;
    node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
    Node(){

    }
    //class linkedList {
    node head;

    void insert(int data) {
        node newNode = new node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        node current = head;

        if (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    void display() {
        node current = head;
        while (current != null) {
            System.out.print(current.data + "-->");
            current = current.next;
        }
        System.out.print("null");
    }
}

public class AdvancedLinkedList {
    public static void main(String[] args) {
        node list = new node();
        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.display();

    }
}