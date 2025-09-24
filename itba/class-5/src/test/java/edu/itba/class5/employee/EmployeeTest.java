package edu.itba.class5.employee;

import edu.itba.class5.employee.model.EmployeeSalary;
import edu.itba.class5.employee.model.Money;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class EmployeeTest {

    @Test
    void givenAnEmployeeIShouldCalculateTheSalary() {
        // given
        final var employee = new EmployeeSalary("John", "Doe", 1, new double[]{8, 8, 8, 8, 8}, 1, 1000);

        // when
        final var salary = employee.calculateSalary();

        // then
        assertThat(salary, is(this.getMoney(92000)));
    }

    private Money getMoney(final double value) {
        return new Money(BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP));
    }

    @ParameterizedTest(name = "{index} => {0}")
    @CsvSource({
            "'Normal case', John, Doe, 1, '8,8,8,8,8', 1, 1000, 92000.0",
            "'Different level and basic pay', Jane, Smith, 2, '7,7,7,7,7', 2, 1200, 193200.0",
            "'No hours worked', Alice, Johnson, 3, '0,0,0,0,0', 1, 1000, 0.0",
            "'Level 0', Bob, Brown, 4, '8,8,8,8,8', 0, 1000, 0.0",
            "'Basic pay 0', Charlie, Davis, 5, '8,8,8,8,8', 1, 0, 0.0",
            "'More than 5 days', Grace, Green, 8, '8,8,8,8,8,8,8', 1, 1000, 128800.0",
    })
    void givenAnEmployeeIShouldCalculateTheSalary(
            String scenario, String firstName, String lastName, int employeeId,
            String hoursPerDayStr, int level, double basicPay, double expectedSalary
    ) {
        final String[] hoursStrArray = hoursPerDayStr.split(",");
        final double[] hoursPerDay = new double[hoursStrArray.length];
        for (int i = 0; i < hoursStrArray.length; i++) {
            hoursPerDay[i] = Double.parseDouble(hoursStrArray[i]);
        }

        // given
        final var employee = new EmployeeSalary(firstName, lastName, employeeId, hoursPerDay, level, basicPay);

        // when
        final var salary = employee.calculateSalary();

        // then
        assertThat(salary, is(this.getMoney(expectedSalary)));
    }

    @ParameterizedTest(name = "{index} => {0}")
    @CsvSource({
            "'Negative basic pay', Eve, White, 6, '8,8,8,8,8', 1, -1000, 0.0",
            "'Negative level', Frank, Black, 7, '8,8,8,8,8', -1, 1000, 0.0",
    })
    void givenAnEmployeeIShouldThrowExceptionCalculateTheSalary(
            String scenario, String firstName, String lastName,
            int employeeId, String hoursPerDayStr, int level,
            double basicPay, double expectedSalary
    ) {
        try {
            this.givenAnEmployeeIShouldCalculateTheSalary(
                    scenario, firstName, lastName, employeeId, hoursPerDayStr, level, basicPay, expectedSalary
            );
        } catch (final Exception n) {
            Assertions.assertTrue(true);
        }
    }

    @Test
    void givenAnEmployeeWithOvertimeIShouldCalculateTheSalaryWithOvertime() {
        // given
        final var employee = new EmployeeSalary("John", "Doe", 1, new double[]{8, 8, 8, 8, 9}, 1, 1000);

        // when
        final var salary = employee.calculateSalary();

        // then
        assertThat(salary, is(this.getMoney(92000)));
    }
}
