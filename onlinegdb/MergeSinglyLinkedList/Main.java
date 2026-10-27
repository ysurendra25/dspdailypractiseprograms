class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;
    int size;
    public void insert(int data) {
        Node n1 = new Node(data);
        Node current = head;
        if(head==null) {
            head = n1;
            size++;
            return;
        }
        while(current.next!=null) {
            current = current.next;
        }
        current.next = n1;
        size++;
    }
    
    public void show() {
        Node current = head;
        if(head==null) {
            IO.println("nothing here");
            return;
        }
        while(current!=null) {
            IO.println(current.data+" ");
            current = current.next;
        }
    }
}

public class Main
{
    void main() {
        LinkedList l1 = new LinkedList();
        l1.insert(1);
        l1.insert(2);
        l1.insert(3);

        // Second linked list
        LinkedList l2 = new LinkedList();
        l2.insert(4);
        l2.insert(5);
        l2.insert(6);
        
        Node l1Current = l1.head;
        while(l1Current.next!=null) {
            l1Current = l1Current.next;
        }
        l1Current.next = l2.head;
        
        l1.show();
        
        IO.println("..............................");
        int rotate = 2;
        if(l1.head==null || rotate>l1.size ||rotate==0) {
            IO.println("cant rotate OR try rotate with an another nuber");
        }
        Node current = l1.head;
        int count = 0;
        Node prev = null;
        Node start = l1.head;
        while(current!=null ) {
            count++;
           if(count==rotate) {
               prev.next = null;
               l1.head = current;
           }
            prev = current;
           current = current.next;
           
           if(current != null && current.next == null) {
    current.next = start;
}

          
        }
        
        l1.show();
            
    }
}
