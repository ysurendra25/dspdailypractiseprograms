package Practiseall;
import java.util.*;

class pgm extends Object{
	int id;
	String name;
	
	pgm(int id,String name) {
		this.id = id;
		this.name = name; 
	}
	void disp() {
		System.out.println(id);
		System.out.println(name);
	}
	public boolean equals(Object obj) {
		pgm p1 = (pgm)obj;
		if(p1.id==this.id && p1.name.equals(this.name)) {
			return true;
		} else {
			return false;
		}
	}
	
}

public class BankThres {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
            pgm p1 = new pgm(1,"suri");
            pgm p2 = new pgm(1,"suri");
            pgm p3 = new pgm(2,"food");
            
           
            
            p1.disp();
            p2.disp();
            
            System.out.println(p1.equals(p2));
            System.out.println(p1.equals(p3));
           
	        
	        
	        sc.close();
	    }
	
}
