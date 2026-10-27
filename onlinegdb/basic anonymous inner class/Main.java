
abstract class Program1 {
	abstract void disp();
	
}
public class Main {

	public static void main(String[] args) {
		Program1 p1 = new Program1(){
		public void disp() {
			System.out.println("inside disp");
		}
		};
      p1.disp();
	}

}
