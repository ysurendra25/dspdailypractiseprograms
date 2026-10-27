class Book {
    int bookId;
    String bname;
    void display() {
        System.out.println("Book id: " + bookId);
        System.out.println("Book Name: " + bname);
    }
}
class Magazine extends Book {
    int mid;
    String author;
    void display1() {
        System.out.println("Magazinr id: " + mid);
        System.out.println("Author name: " + author);
    }
    
}
class Newspaper extends Book {
    int nid;
    String nname;
    void display2(){
    System.out.println("News Paper id: " + nid);
    System.out.println("News paper name: " + nname);
    }
}


public class Main
{
	public static void main(String[] args) {
		Magazine m = new Magazine();
		m.mid = 98;
		m.author = "suresh";
		m.bookId = 99;
		m.bname="Naa saavu nenu sasta";
		m.display1();
		m.display();
		
		Newspaper n = new Newspaper();
		n.nid = 123;
		n.nname="BBC";
		n.bookId=112;
		n.bname="Naa istam";
		n.display();
		n.display2();
	}
}
