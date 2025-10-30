public class EmployeeSalaryUpdate {
    static int basic = 20000;
    static int bonus = 5000;
    public static int calculateSalary(int basic ,int bonus){
        System.out.println("Total Salary :");
        return basic + bonus;
    }
    public static void main(String[] args) {
        System.out.println(calculateSalary(basic, bonus));
    }
}