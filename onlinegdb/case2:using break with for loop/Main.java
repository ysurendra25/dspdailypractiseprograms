public class Main
{
	public static void main(String[] args) {
		for(i =1;i <= 3;i++) {
		    for(j =1; j <= 3;j++) {
		        System.out.println(j);
		        break;
		    }
		}
	}
}  

//first i =1 and j=1 values print avuthayi enduku ante first print statement vundi taruvatha break avuthundi akkada j and i =1 matrame break avuthundi.taruvatha increment avuthundi like i =2 appudu i =2 and j=1 value print chesi break ayipothundi. and it continues.....//



//if you want break all loops once matches to the statement use outer:(break outer)


public class Main
{
	public static void main(String[] args) {
	    outer:
		for(int i =1;i <= 3;i++) {
		    for(int j =1; j <= 3;j++) {
		        System.out.println("i: " +i+" j: "+j);
		        break outer;
		    }
		}
	}
}