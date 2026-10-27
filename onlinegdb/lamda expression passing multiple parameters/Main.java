//your passing two parameters in a method using lamda expression.
interface Program {
	void disp(int a, int b);
}
public class Main {

	public static void main(String[] args) {
		Program p = (int a, int b) ->System.out.println("inside disp:" + (a+b));
		p.disp(10,20);  
	}
	

}
