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
    public void insertBegin(int data) {
        Node n1 = new Node(data);
        if(head==null) {
            head = n1;
            return;
        }
        n1.next = head;
        head = n1;
        return;
    }
    public void insert(int pos,int data) {
        Node n1 = new Node(data);
        Node temp=head;
        if(pos<=1) {
            n1.next = head;
            head = n1;
        }
        for(int i=0;i<pos-1 && temp!=null;i++) {
            temp = temp.next;
        }
        n1.next = temp.next;
        temp.next = n1;
    }
    public void show() {
        Node current = head;
        while(current!=null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
    public void show1() {
        Node current = head;
        System.out.println(current.next.next.data);
    }
    public void reverse() {
        Node prev = null;
        Node current = head;
        while(current != null) {
            Node nextNode = current.next;
            
            current.next = prev;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        head = prev;
    }
}

public class Main
{
	public static void main(String[] args) {
	    LinkedList l1 = new LinkedList(); 
        l1.insertBegin(10);
        l1.insertBegin(20);
        l1.insertBegin(30);
        l1.insertBegin(50);
        l1.insert(2,40);
        l1.insert(1,90);
        
        l1.reverse();
        
        l1.show();
        
        
        
	}
}
