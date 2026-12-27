 /*
 * Name: Pamela Bonsu saamah Osei
 * Student ID: 22439571
 * Question: Monthly Staff Payroll Test
 */

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Ama Mensah", "STF001", 4500.0),
            new HourlyEmployee("Kwame Boateng", "STF002", 25.0, 175.0),
            new CommissionEmployee("Akua Owusu", "STF003", 2000.0, 15000.0, 0.10),
            new Intern("Kojo Appiah", "STF004")
        };

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}
