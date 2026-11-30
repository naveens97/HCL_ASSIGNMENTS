public class TechnicalEmployee extends Employee {
    double basicSalary;
    int rating;

    public TechnicalEmployee(String employeeName, double basicSalary, int rating) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.rating = rating;
    }

    public double calculateBonus() {
        return basicSalary * rating * 2 / 100;
    }

    public double calculateBonus(double salary, int employeeRating) {
        return salary * employeeRating * 2 / 100;
    }

    public double getTotalEarnings() {
        return basicSalary + calculateBonus();
    }
}
