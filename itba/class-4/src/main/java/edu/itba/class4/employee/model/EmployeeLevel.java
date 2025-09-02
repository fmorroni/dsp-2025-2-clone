package edu.itba.class4.employee.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum EmployeeLevel {
	MANAGER(2), REGULAR(1), DIRECTOR(3);
	private final int coefficient;
}
