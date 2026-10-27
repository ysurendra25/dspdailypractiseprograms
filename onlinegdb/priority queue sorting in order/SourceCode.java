package Practiseall;
import java.util.*;

public class PriorityPro {

	public static void main(String[] args) {
		PriorityQueue p1 = new PriorityQueue();
		p1.add(15);
		p1.add(150);
		p1.add(25);
		p1.add(3);
		p1.add(45);
		p1.add(200);
        Collections.reverseOrder();
		System.out.println(p1);
		
		while(!p1.isEmpty()) {
			System.out.println(p1.poll());
		}
		
	    System.out.println(p1);//here all elements removed from p1 thats why giving empty.
	

	}

}
