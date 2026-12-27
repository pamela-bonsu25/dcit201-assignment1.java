/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: Q5 - Intern
 */

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
