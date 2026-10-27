//in lamda expression you can pass only one method thats why you dont need to mention method name main class directly you can print
interface Program {
	void disp(int a);
}

public class InterfaceInner {

	public static void main(String[] args) {
		Program p = (int a) ->System.out.println("inside disp:" + a);
		p.disp(10);  
	}
	

}
