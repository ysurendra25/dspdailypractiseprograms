//here applying i value in if loop
public class Main
{
	public static void main(String[] args) {
		for(int i = 1;i<=3;i++) {
		    for(int j =1;j<=4;j++) {
		        if(i==1) {
		            break;
		        }
		        System.out.println("i: "+i+" j: " +j);
		    }
		}
	}
}


//anyway logic is simple every time that if i==1 means we are breaking inner loop not outer loop if you want to break outer loop means read all cases.
