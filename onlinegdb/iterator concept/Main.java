
import java.util.*;

public class Main {
   public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	   ArrayList a1 = new ArrayList();
	   a1.add(100);
	   a1.add(200);
	   a1.add(300);
	   a1.add(400);
	   a1.add(500);
	   a1.add(600);
	   a1.add(8);
	   System.out.println(a1);
	   
	   System.out.print("[");
	   Iterator t1 = a1.iterator();
	   while(t1.hasNext()) {
		   System.out.print(t1.next());
		   if(t1.hasNext()==true) {
			   System.out.print(", ");
		   }
	   }
	   System.out.print("]");
	   
	
	
   }
}