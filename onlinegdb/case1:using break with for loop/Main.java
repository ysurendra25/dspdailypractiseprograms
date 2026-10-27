
public class Main
{
	public static void main(String[] args) {
		for(int i = 1;i <= 3; i++) {
		    for (int j = 1;j <= 3;j++) {
		        if(j == 2) {
		            break;
		        }
		        System.out.println("i: "+i+" j: " + j);
		    }
		}
	}
}
 
 //akkada break baduluga continue isthe appudu j==2 ane line matrame break avuthundi tarvatha i=1 j=3 print avuthundi.
 
//akkada j value equals to 2 ayyinappudu break avuthundi.tarvata i value increment avuthundi.so akkada j==2 true ayithe if loop matrame break avuthundi migitavi anni normal gane vuntundi.malli same alage execute avuthundi.




public class Main
{
	public static void main(String[] args) {
		for(int i = 1;i <= 3; i++) {
		    for (int j = 1;j <= 3;j++) {
		        if(j == 2) {
		            continue;
		        }
		        System.out.println("i: "+i+" j: " + j);
		    }
		}
	}
}