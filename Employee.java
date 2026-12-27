/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: Monthly Staff Payroll - Employee
 */

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatedPay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return staffId + " | " + name + " | " + getRole() + " | " + calculatedPay();
    }
}
