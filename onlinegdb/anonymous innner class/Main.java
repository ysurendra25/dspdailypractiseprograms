abstract class program {
    abstract void disp1();
    abstract void disp2();
}

 class Main {
    public static void main(String[] args) {
        program p1 = new program() {
            void disp1() {
                System.out.printf("done");
            }
            void disp2() {
                System.out.printf("done");
            }
        };
        p1.disp1();
        p1.disp2();
    }
}