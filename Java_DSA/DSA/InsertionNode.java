package DSA;
class Nodes{
    int data;
    Nodes next;

    Nodes(int data){
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Nodes head;

    void insert(int data) {
        Nodes newNode = new Nodes(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Nodes current = head;

        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }
    void display() {
        Nodes current = head;
        while (current != null) {
            System.out.print(current.data + "-->");
            current = current.next;
        }
        System.out.print("null");
    }
}
public class InsertionNode {
    public static void main(String[] args){
        LinkedList list = new LinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.display();
    }
}
