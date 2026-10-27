


import java.util.Scanner;
class calc {
    public static int addition(int x,int y) {
        return x+y;
    }
     public static int subtraction(int x,int y) {
        return x-y;
}
       public static int multiplication(int x,int y) {
        return x*y;
       }
        public static int division(int x,int y) {
        return x/y;
        }
}

//u can clearly observe that by using static only we directly called the method without creating object.
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String operation = sc.nextLine();
		int x = sc.nextInt();
		int y = sc.nextInt();
		
		switch(operation) {
		    case "addition": System.out.println(calc.addition(x,y));
		    break;
		    case "subtraction":System.out.println(calc.subtraction(x,y));
		    break;
		    case "multiplication": System.out.println(calc.multiplication(x,y));
		    break;
		    case "division" :System.out.println(calc.division(x,y));
		    break;
		    default : System.out.println("invalid operation");
		}
	}
}
