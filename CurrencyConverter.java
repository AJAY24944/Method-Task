public class CurrencyConverter {
    static double dollarRate = 84.5;
    public static double convertToINR(double usd){
        double ind = usd * dollarRate;
        System.out.println(usd + " USD = " + ind + "INR");
        return usd;

    }
    public static void main(String[] args) {
        convertToINR(1);
      convertToINR(5);
        convertToINR(20);
    }

}
