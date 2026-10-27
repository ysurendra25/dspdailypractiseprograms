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
    Node tail;
    int size;
    LinkedList() {
        this.head = null;
        this.tail = tail;
        this.size = 0;
    }
    
    public void insert(int data) {
        Node n1 = new Node(data);
        if(head == null) {
            head = n1;
            tail = n1;
            size++;
            return;
        }
        tail.next = n1;
        tail = n1;
    }
    public void show() {
        Node current = head;
        while(current!=null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}

public class Main
{
	public static void main(String[] args) {
		LinkedList l1 = new LinkedList();
		for(int i=0;i<5;i++) {
		    l1.insert(i);
		}
		l1.show();
	}
}
