import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int employeeType = scan.nextInt();
        Employee emp;
        if (employeeType == 1) {
            String name = scan.next();
            double basicSalary = scan.nextDouble();
            int rating = scan.nextInt();
            emp = new TechnicalEmployee(name, basicSalary, rating);
        } else {
            String name = scan.next();
            double salesAmount = scan.nextDouble();
            emp = new SalesEmployee(name, salesAmount);
        }
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.printf("Bonus: %.2f\n", emp.calculateBonus());
        System.out.printf("Total Earnings: %.2f\n", emp.getTotalEarnings());
    }
}
