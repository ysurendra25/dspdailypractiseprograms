//we can use 2 interfaces as parent and one is as a child in normal class its not possible but in in this possible

interface Work {
	void doWork();
}

interface Project {
	void doProject();
}

class Pass implements Work,Project {
	public void doWork() {
		System.out.println("doing work");
	}
	public void doProject() {
		System.out.println("doing project");
	}
}

public class Main {

	public static void main(String[] args) {
		
		Pass p = new Pass();
		p.doWork();
		p.doProject();

	}

}
