

import java.util.*;
public class Main
{
	public static void main(String[] args) {
		String s1 = "Welcome to GDB Online dkfjglkjef eflj jfghbjfe fdgjbfe fjgb";
  
        String words[] = s1.split(" ");
        for(int i=0;i<words.length-1;i++) {
            for(int j=0;j<words.length-i-1;j++) {
                char c1 = words[j].charAt(0);
                c1 = Character.toLowerCase(c1);
                char c2 = Character.toLowerCase(words[j+1].charAt(0));
                if(c1>c2) {
                    String temp = words[j].toLowerCase();
                    words[j] = words[j+1].toLowerCase();
                    words[j+1] = temp.toLowerCase();
                }
            }
        }
       
       for(String word:words) {
           System.out.print(word+" ");
       }
    
	}
}
