
public class Main
{
	public static void main(String[] args) {
		int num = 5;
		int fib1 = 0;
		int fib2 = 1;
		System.out.println(fib1);
		if(num>1) {
		    System.out.println(fib2);
		} 
		    int i=2;
		    while(i<num) {
		        int fib3=fib1+fib2;
		        System.out.println(fib3);
		        fib1=fib2;
		        fib2=fib3;
		        i++;
		    }
		}
	}

