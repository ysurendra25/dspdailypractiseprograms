class Car{
   String color;
   int carno;
   void speed(){
       System.out.println("going very fast");
   }
}
public class Main
{
	public static void main(String[] args) {
	    Car s1 = new Car();
		s1.color = "red";
		s1.carno = 3333;
		s1.speed();
		System.out.println(s1);
		System.out.println(s1.color);
		System.out.println(s1.carno);
	}
}
