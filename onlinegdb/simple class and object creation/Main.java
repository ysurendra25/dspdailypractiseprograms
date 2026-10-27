class Person {
    int age;
    String name;
    String email;
    void work() {
        System.out.println("working");
    }
    void sleep() {
        System.out.println("sleeping");
    }
}


public class Main
{
	public static void main(String[] args) {
		Person p = new Person();
		p.age=21;
		p.name="surendra";
		p.email="surendra@gmail.com";
		System.out.println(p.age+p.name+p.email);  //we can write these in different print statement.
		p.work();
		p.sleep();
	}
}
