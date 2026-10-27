package Collection;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Practise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        
       String combinedstr = s1+s1;
       if(combinedstr.contains(s2)) {
    	   System.out.println("rotation");
       } else {
    	   System.out.println("not rotation");
       }
        
        
        
        
    }
}