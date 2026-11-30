import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int employeeType = scan.nextInt();
        int employeeId = scan.nextInt();
        String employeeName = scan.next();
        Employee emp;
        if (employeeType == 1) {
            double monthlySalary = scan.nextDouble();
            emp = new FullTimeEmployee(employeeId, employeeName, monthlySalary);
        } else {
            int workingDays = scan.nextInt();
            double dailyRate = scan.nextDouble();
            emp = new ContractEmployee(employeeId, employeeName, workingDays, dailyRate);
        }
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.printf("Salary: %.2f\n", emp.calculateSalary());
    }
}
