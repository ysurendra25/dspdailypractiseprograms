
import java.util.*;

class UnderAgeException extends Exception {
	UnderAgeException() {
		super("you have time");
	}
}
class OverAgeException extends Exception {
    OverAgeException() {
        super("age exceded");
    }
}


 class CustomExceptionPgm {
         Scanner sc = new Scanner(System.in);
         int age;
         void disp() {
        	 System.out.println("enter age:");
        	 age = sc.nextInt();
        	 
         }
         
         void verify() throws UnderAgeException,OverAgeException {
        	 UnderAgeException uae = new UnderAgeException();
        	 OverAgeException oae = new OverAgeException();
        	 if(age<18) {
        		 throw uae;
        	 } else if(age>65){
        		 throw oae;
        	 } else {
        	     System.out.println("you can take");
        	 }
         }
        
    }

public class Main {

	public static void main(String[] args) {
		CustomExceptionPgm ce = new CustomExceptionPgm();
		
		try {
			ce.disp();
			ce.verify();
		} catch (UnderAgeException e) {
			
			e.printStackTrace();
		}
		catch(OverAgeException e2) {
		    e2.printStackTrace();
		}

	}

}

