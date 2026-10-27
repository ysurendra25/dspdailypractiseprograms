import java.util.*;
class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; }
}

class LinkedList {
    Node head;

    // Insert at end
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void show(List a1) {
        
        Node current = head;
        while (current != null) {
            a1.add(current.data);
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }
    public void sort() {
        Node outer = head;
        while(outer.next!=null) {
            Node current = outer;
            while(current.next!=null) {
               if(current.data>current.next.data) {
                   int temp = current.data;
                   current.data = current.next.data;
                   current.next.data = temp;
               }
               current = current.next;
            }
            outer = outer.next;
        }
    }
}
public class Main
{
	public static void main(String[] args) {
		int[][] a = {
            {11, 2, 33},
            {42, 65},
            {61, 72, 28, 49}
        };
        
        LinkedList l1 = new LinkedList();
        for(int i=0;i<a.length;i++) {
            for(int j=0;j<a[i].length;j++) {
                l1.insert(a[i][j]);
            }
        }
        ArrayList a1 = new ArrayList();
        
        l1.sort();
        l1.show(a1);
        IO.println(a1);
	}
}
