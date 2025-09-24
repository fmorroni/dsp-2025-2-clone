package edu.itba.class5.employee.model;

import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
public class EmployeeSalary {
    public static final double BASIC_HOURS_PER_DAY = 8;
    public static final double BASIC_SALARY_COEFFICIENT = 2.30;
    private final Employee employee;
    private final Money basicPay;
    private final List<Duration> worktimePerDay;

    public EmployeeSalary(
            String firstName, String lastName, int employeeId,
            double[] hoursPerDay, int level, double basicPay
    ) {
        this.employee = new Employee(firstName, lastName, employeeId, EmployeeLevel.valueOf(level));
        this.basicPay = Money.from(basicPay);
        this.worktimePerDay = Arrays.stream(hoursPerDay).mapToLong(hours -> (long) hours * 60).mapToObj(Duration::ofMinutes).toList();
    }

    public Money calculateSalary() {
        final var totalNormalHours = this.getTotalNormalHours();
        return this.getDailyPay().by(totalNormalHours);
    }

    private Money getDailyPay() {
        return this.basicPay.by(this.employee.level().getCoefficient()).by(BASIC_SALARY_COEFFICIENT);
    }

    private float getTotalNormalHours() {
        return this.worktimePerDay.stream().map(Duration::toMinutes).reduce(0L, Long::sum) / 60f;
    }
}
