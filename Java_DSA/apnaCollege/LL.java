package apnaCollege;

import java.util.ArrayList;

public class LL {
    Node head;
    class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return;
        }

        Node currNode = head;
        while(currNode.next!=null){
            currNode = currNode.next;
        }

        currNode.next = newNode;
    }

    public void delFirst(){
        if(head==null){
            System.out.println("This is an empty list");
            return;
        }

        Node currNode = head;
        head = currNode.next;
    }

    public void delLast(){
        if(head==null){
            System.out.println("This is an empty list");
            return;
        }
        if(head.next==null){
            head = null;
            return;
        }
        Node secLast = head;
        Node last = head.next;
        while(last.next!=null){
            last = last.next;
            secLast = secLast.next;
        }
        secLast.next = null;
    }

    public void reverseList(){
        if(head == null || head.next==null){
            System.out.println("You have 0 or 1 element so cant reverse it!!!");
            return;
        }

        ArrayList<Integer> list = new ArrayList<Integer>();

        Node currNode = head;
        while(currNode != null){
            list.add(currNode.data);
            currNode = currNode.next;
        }

        currNode = head;
        for(int i = list.size()-1; i>=0; i--){
            currNode.data = list.get(i);
            currNode = currNode.next;
        }

    }

    public void reverse(){
        if(head == null || head.next==null){
            System.out.println("You have 0 or 1 element so cant reverse it!!!");
            return;
        }
        Node prevNode = head;
        Node currNode = head.next;
        while(currNode!=null){
            Node nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }
    public void print(){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data+"->");
            currNode = currNode.next;
        }
        System.out.println("NUll");
    }

    public static void main(String[] args){
        LL list = new LL();

        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        list.print();
        list.addLast(4);
        list.print();

//        list.delFirst();
//        list.print();
//        list.delLast();
//        list.print();
//        list.reverseList();
        list.reverse();
        list.print();


    }
}
