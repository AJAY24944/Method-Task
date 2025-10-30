public class CombineLocalandStatic {
    static int rate = 10;
    public static int calculateAmount(){
        int amount = 500;
        int a = amount;
        System.out.println(rate + amount);
        return a; 
    }
    public static void main(String[] args) {
        calculateAmount();
    }
}