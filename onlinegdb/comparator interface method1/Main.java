

public class Student{
      int id;
      String name;
      double marks;
	  public Student(int id, String name, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	  }
      
      public String toString() {
    	  return id+" " +name+ " "+marks;
      }
     
}


public class Main {

	public static void main(String[] args) {
		ArrayList<Student> a1 = new ArrayList();
		a1.add(new Student(11,"ram",78.9));
		a1.add(new Student(12,"bheem",80.9));
		a1.add(new Student(13,"somu",45.99));
		
		System.out.println(a1);
		
		SortingHelper sh = new SortingHelper();
		Collections.sort(a1,sh);
        System.out.println(a1);
	}

}


public class SortingHelper implements Comparator<Student> {
	public int compare(Student ss1,Student ss2) {
		return (int)(ss1.marks - ss2.marks);
	}
}


