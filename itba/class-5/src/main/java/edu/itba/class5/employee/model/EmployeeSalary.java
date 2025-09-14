package edu.itba.class5.employee.model;

import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
public class EmployeeSalary {
	public static final double BASIC_SALARY_COEFFICIENT = 2.30;
	private static final int NORMAL_HOURS = 8 * 60; // in minutes
	private final Employee employee;
	private final Money basicPay;
	private final List<Duration> hoursPerDay;

	public EmployeeSalary(String firstName, String lastName, int employeeId, double[] hoursPerDay, int level,
			double basicPay) {
		this.employee = new Employee(firstName, lastName, employeeId, EmployeeLevel.valueOf(level));
		this.basicPay = Money.from(basicPay);
		this.hoursPerDay = Arrays.stream(hoursPerDay).mapToLong(hours -> (long) hours * 60)
				.mapToObj(Duration::ofMinutes).toList();
	}

	public Money calculateSalary() {
		final var totalNormalHours = this.getTotalNormalHours();
		final var extraHoursPay = this.basicPay.by(this.getExtraHours()).by(1.5);

		return this.getDailyPay().by(totalNormalHours).add(extraHoursPay);
	}

	private Money getDailyPay() {
		return this.basicPay.by(this.employee.level().getCoefficient()).by(BASIC_SALARY_COEFFICIENT);
	}

	private float getTotalNormalHours() {
		return this.hoursPerDay.stream().map(Duration::toMinutes)
				.map(hours -> hours > NORMAL_HOURS ? NORMAL_HOURS : hours).reduce(0L, Long::sum) / 60f;
	}

	private float getExtraHours() {
		return this.hoursPerDay.stream().map(Duration::toMinutes).filter(minutes -> minutes > NORMAL_HOURS)
				.map(minutes -> minutes - NORMAL_HOURS).reduce(0L, Long::sum) / 60f;
	}
}
