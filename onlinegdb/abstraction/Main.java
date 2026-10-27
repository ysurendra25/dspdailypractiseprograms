//so think like in parent class there are n number of abstract methods but logic prakaram chusthe child class extend
//chesetappudu anni methods ni override but niku anni avasaram ledhu so simple ga abstract(16th and 25th line) ani class mundu isthe saripothundi.
abstract class Parent {
	 abstract void disp1();
	 abstract void disp2();
	 abstract void disp3();
	 abstract void disp4();
	 abstract void disp5();
	 abstract void disp6();
	 abstract void disp7();
	 abstract void disp8();
	 abstract void disp9();
	 abstract void disp10();
}
//
abstract class  Child1 extends Parent {
	 public void disp1() {
		System.out.println("disp1 in child1");
	}
     public void disp2() {
		System.out.println("disp2 in child1");
	}
}
//
abstract class  Child2 extends Parent {
	 public void disp1() {
		System.out.println("disp1 in child2");
	}
	 public void disp2() {
		System.out.println("disp2 in child2");
	}
}

public class Upcastpgm {
    public static void main(String[] args) {
	  
        Parent p1 = new Child1();
    	Parent p2 = new Child2();
    	
    	access(p1);
    	access(p2);
    	
    	
    } 
    public static void access(Parent p) {
    	p.disp1();
    	p.disp2();
    }
}

