 package Practiseall;
import java.util.*;

class Student extends Object {
	int id;
	String name;
	Student(int id,String name) {
		this.id = id;
		this.name = name;
	}
	public boolean equals(Object obj) {
		Student s = (Student)obj;
		if(s.id==this.id && s.name.equals(this.name)) {
			return true;
		} else {
			return false;
		}
	}
	
	public int hashCode() {
		return Objects.hash(id,name);
	}
	public String toString() {
		return id + " " + name;
	}
	
}


public class BankThres {
	    public static void main(String[] args) {
	       Student s1 = new Student(1,"suri");
	       Student s2 = new Student(1,"suri");
	       Student s3 = new Student(2,"ravi");
	       
	       System.out.println(s1.equals(s2));
	       System.out.println(s1.equals(s3));
	       
	       HashSet h1 = new HashSet();
	       h1.add(s1);
	       h1.add(s2);
	       h1.add(s3);
	       
	       System.out.println(h1);
	       
	    }
	
}
