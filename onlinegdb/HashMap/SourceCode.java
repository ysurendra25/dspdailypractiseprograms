package Collection;
import java.util.*;
public class ArrayList1 {

	public static void main(String[] args) {
		Map<String,Integer> rFood = new HashMap<>();
		rFood.put("dosa", 30);
		rFood.put("idly", 40);
		rFood.put("puri", 35);
		rFood.put("eggrice", 50);
		rFood.put("biryani", 120);
		
		System.out.println(rFood);
		System.out.println(rFood.keySet());
		System.out.println(rFood.containsKey("idly"));
		
		
		for(Map.Entry<String, Integer> entry1:rFood.entrySet()) 
		{
			System.out.println(entry1.getKey()+" "+entry1.getValue());
		}
		
	}

}
