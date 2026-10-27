class Book {
    private static int page;
    public static void setData(int x) {
        if (x>0) {
            page = x;
        } else {
            System.out.println("invalid");
        }
    }
    public static int getData() {
        return page;
    }
}


public class Main
{
	public static void main(String[] args) {
		Book.setData(10);
		System.out.println(Book.getData());
	}
}
