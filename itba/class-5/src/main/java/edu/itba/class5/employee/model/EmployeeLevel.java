package edu.itba.class5.employee.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum EmployeeLevel {
	ZERO(0), REGULAR(1), MANAGER(2), DIRECTOR(3);
	private final int coefficient;

	public static EmployeeLevel valueOf(int coefficient) {
		return Arrays.stream(EmployeeLevel.values()).filter(level -> level.getCoefficient() == coefficient).findFirst()
				.orElseThrow();
	}
}
