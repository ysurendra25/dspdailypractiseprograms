package ss;

class Calculation {
	private static int num1; 
	private static int num2;
	public static void disp(int x,int y) {
		num1 = x;
		num2 = y;
	}
	public static int add() {
		return num1+num2;
	}
	public static int sub() {
		return num1-num2;
	}
}



public class s10 {
public static void main(String[] args) {
	Calculation c1 = new Calculation();
	c1.disp(10,5);
	int res = c1.add();
	System.out.println(res);
	System.out.println(c1.sub());
	c1.disp(10,10);
	System.out.println(c1.add());
    System.out.println(c1.sub());
}
}
