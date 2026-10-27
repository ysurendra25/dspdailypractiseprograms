class Node {
    int data;
    Node prev;
    Node next;
    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
class LinkedList {
    Node head;
    Node tail;
    int size;
    LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    public void insert(int data) {
        Node n1 = new Node(data);
        if(head==null) {
            head = n1;
            tail = n1;
            size++;
            return;
        }
        tail.next = n1;
        n1.prev = tail;
        tail = n1;
        size++;
    }
    public void showFront() {
        Node current = head;
        while(current!=null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
    public void showBack() {
        Node current = tail;
        while(current!=null) {
            System.out.println(current.data);
            current = current.prev;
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
		l1.showFront();
		l1.showBack();
	}
}
