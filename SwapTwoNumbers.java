public class SwapTwoNumbers {
    static int x = 10;
    static int y = 20;
    public static void swap(){
        int a;
        a = x;
        x = y; 
        y = a;
        System.out.println("Swapped values");
    }
    public static void main(String[] args) {
        swap();
        System.out.println("x = "+x);
        System.out.println("y = "+y);
    }
}
