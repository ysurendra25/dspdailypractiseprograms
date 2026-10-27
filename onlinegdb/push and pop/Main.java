package Collection;
import java.util.*;
import java.util.Iterator;
public class ArrayList4 {

	public static void main(String[] args) {
		LinkedList h1 = new LinkedList();
		h1.push(100);
		h1.push(200);
		h1.push(300);
		h1.push(400);
		h1.push(500);
		
		System.out.println(h1);
		h1.pollFirst();
		
		System.out.println(h1);
		h1.removeLast();
		System.out.println(h1);

	}

}
