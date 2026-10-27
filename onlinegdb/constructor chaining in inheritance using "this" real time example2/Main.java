//another realtime use of this in inheritance, we can insert default values if the person not given any details

class Bank {
	String account;
	String type;
	double balance;
	
	Bank(String account) {
		this(account,"Savings");
	}
	Bank(String account,String type) {
		this(account,"Savings",1000.00);
	}
	Bank(String account,String type,double balance) {
		this.account = account;
		this.type = type;
		this.balance = balance;
	}
	
	void display() {
		System.out.println("Account: " + account);
		System.out.println("Type: " + type);
		System.out.println("Balance: " + balance);
	}
}

public class Main {
  public static void main(String[] args) {
	  Bank b = new Bank("SBI");
	  b.display();
	  
	  System.out.println();
	  
	  Bank b1 = new Bank("UCO","Current",22000.00);
	  b.display();
  }
}
 