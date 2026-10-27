//in 8,9 line we implemented "this" it is used in the same class only.

class Jio {
	String number;
	int plan;
	int validity;
	Jio(String number) {
		this(number,299,28);
	}
	Jio(String number,int plan) {
		this(number,plan,28);
	}
	Jio(String number,int plan,int validity) {
		this.number = number;
		this.plan = plan;
		this.validity = validity;
	}
	void display() {
	System.out.println("number:" + number + " plan: " + plan + " validity: " + validity);
	}
}


public class Main {

	public static void main(String[] args) {
		Jio j = new Jio("9949466412");
		j.display();
		

	}

}
