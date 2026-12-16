package lab;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Employee(String name, BigDecimal monthlySalary) {
    private static final BigDecimal THRESHOLD = new BigDecimal("100000");

    public Employee {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (monthlySalary == null || monthlySalary.signum() <= 0) {
            throw new IllegalArgumentException("Monthly salary must be positive");
        }
    }

    public BigDecimal calculateAnnualSalary() {
        return monthlySalary.multiply(BigDecimal.valueOf(12));
    }

    public BigDecimal calculateBonus() {
        int percent = monthlySalary.compareTo(THRESHOLD) <= 0 ? 10 : 15;
        return monthlySalary.multiply(BigDecimal.valueOf(percent, 2))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {
        Employee employee = new Employee("Ayesha", new BigDecimal("100000"));
        System.out.println("Employee: " + employee.name());
        System.out.println("Monthly salary: Rs. " + employee.monthlySalary());
        System.out.println("Annual salary: Rs. " + employee.calculateAnnualSalary());
        System.out.println("Bonus: Rs. " + employee.calculateBonus());
    }
}
