package DSA;
class node {
    int data;
    node next;
    node(int data) {
        this.data = data;
        this.next = null;
    }

    node() {
    }

    node head;

    void insert(int data) {
        node newNode = new node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        node current = head;

        while (current.next != null) {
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

public class NodeClass {
    public static void main(String[] args) {

        node list = new node();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.insert(50);


        list.display();
    }
}