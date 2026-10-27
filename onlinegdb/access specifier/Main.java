//FOR THIS PROGRAM USE ECLIPSE...

class Parent {
    protected void disp() {        //here u can give any access specifier but in child that specifier must be stronger than the Parent
        System.out.println("disp1 in Parent");
    }
}
class Child {
    public void disp() {                   //this spercifier is valid like u can give...
        System.out.println("disp1 in child");
    }
}



class Main {
    public static void main(String[] args) {
        
    }
}