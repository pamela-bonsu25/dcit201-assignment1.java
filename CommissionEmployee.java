/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: Q4 - CommissionEmployee
 */

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatedPay() {
        return super.calculatedPay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
    

