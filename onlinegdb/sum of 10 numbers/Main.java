
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		        Scanner scanner = new Scanner(System.in);
		        int N = scanner.nextInt();
		        int sum = 1; 
		        int Evensum = 0;
		        int Oddsum = 0;
		        for (int i = 1; i <= 10; i++) {
		            if(i % 2 == 0){
		                Evensum = Evensum+i;
		                System.out.println(Evensum);
		            }
		            else {
		                Oddsum = Oddsum+i;
		                System.out.println(Oddsum);
		            }
		        }
		        
		    }
		

	}


