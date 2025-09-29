package SRPONE;

public class Main {
    public static void main(String[] args) {
        // Create an employee object
        Employee emp = new Employee("Musthafa", "Developer", 50000);

        // Use the bonus calculator
        EmployeeBonusCalculator bonusCalc = new EmployeeBonusCalculator();
        double bonus = bonusCalc.calculateBonus(emp);
        System.out.println("Bonus: " + bonus);

        // Use the report generator
        EmployeeReportGenerator reportGen = new EmployeeReportGenerator();
        reportGen.generatePerformanceReport(emp);

        // Use the repository to save the employee
        EmployeeRepository repository = new EmployeeRepository();
        repository.saveToDatabase(emp);
    }
} 