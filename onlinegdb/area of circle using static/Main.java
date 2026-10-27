import java.util.Scanner;

class Calculation {
    public static int rect(int a,int b){
        return a*b;
    }
    public static double cir(int c){
        return 3.14*c*c;
    }                                                            //note; in output you need to enter "Rectanle or Circle"
}                                                                  //after you give input numbers


public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String op = sc.nextLine();
		
		switch(op) {
		    case "Rectangle":
		        int a = sc.nextInt();
		        int b = sc.nextInt();
		        System.out.println("The area of rectangle: "+Calculation.rect(a,b));
		        break;
		        case "Circle":
		            int c = sc.nextInt();
		            System.out.println("The area of Circle: "+Calculation.cir(c));
		            break;
		        default: System.out.println("Invalid operation");
		}
	}
}
