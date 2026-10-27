class Book{
    private static int page;
    public static void setData(int x) {
        if(x>0){                                    //basically we are not giving permission to access everyone.
        page=x;                                     //if no one using means its become useless
        } else {                                     //so we are using private and providing access by using set,get data methods
            System.out.println("Invalid page number given");
        }
    }
    public static void getData(){
        System.out.println(page);
    }
}
//so page number is not in negetive numbers..

public class Main
{
	public static void main(String[] args) {
		Book.setData(10);
		Book.getData();
	}
}
