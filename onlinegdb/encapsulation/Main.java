class Book{
    private int page;
    public void setData(int x) {
        if(x>0){                                    //basically we are not giving permission to access everyone.
        page=x;                                     //if no one using means its become useless
        } else {                                     //so we are using private and providing access by using set,get data methods
            System.out.println("Invalid page number given");
        }
    }
    public void getData(){
        System.out.println(page);
    }
}
//so page number is not in negetive numbers..

public class Main
{
	public static void main(String[] args) {
		Book b1 = new Book();
		b1.setData(10);
		b1.getData();
	}
}
