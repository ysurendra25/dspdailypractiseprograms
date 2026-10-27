import java.util.*;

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
        if(head==null) {
            head = n1;
            size++;
            return;
        }
        Node current = head;
        while(current.next!=null) {
            current = current.next;
        }
        current.next = n1;
        size++;
    }
    public void show() {
        if(head==null) {
            System.out.println("Nothing to sho3w!");
            return;
        }
        Node current = head;
        while(current!=null) {
            IO.println(current.data);
            current = current.next;
        }
    }
    public void rotate(int pos) {
        if(pos>=size || pos==0 ||head==null) {
            IO.println("cant rotate!");
            return;
        }
        Node prev = null;
        Node current = head;
        Node start = head;
        int count =0;
        while(count<pos) {
            prev = current;
            current = current.next;
            count++;
        }
        prev.next = null;
        head = current;
        while(current.next != null) {
            current = current.next;
        }
        current.next = start;
    }
}




public class Main
{
	public static void main(String[] args) {
		LinkedList l1 = new LinkedList();
		for(int i=1;i<=5;i++) {
		    l1.insert(i);
		}
		int data = 2;
		l1.rotate(data);
		l1.show();
	}
}
