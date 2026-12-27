/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: Q3 - HourlyEmployee
 */

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatedPay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double overtime = hoursWorked - 160;
        return (160 * hourlyRate) + (overtime * hourlyRate * 1.5);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
