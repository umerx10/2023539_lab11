package lab;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {
    @Test
    void annualSalaryExcludesBonus() {
        Employee employee = new Employee("Ali", new BigDecimal("80000.25"));
        assertEquals(new BigDecimal("960003.00"), employee.calculateAnnualSalary());
    }

    @ParameterizedTest
    @CsvSource({"80000,8000.00", "99999.99,10000.00", "100000,15000.00",
                "120000,18000.00", "100000.10,15000.02"})
    void bonusUsesMonthlySalary(BigDecimal salary, BigDecimal expected) {
        assertEquals(expected, new Employee("Ali", salary).calculateBonus());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"0", "-0.01"})
    void rejectsInvalidSalary(BigDecimal salary) {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", salary));
    }
}
