package edu.itba.class1.intro;

import java.util.Arrays;

public class HAndAvg {
	String aAndH(int[] gs) {
		final var average = Arrays.stream(gs).average().orElse(0.0);
		final double maxGrade = Arrays.stream(gs).max().orElse(0);
		return String.format("A&H:%.1f,%.1f", average, maxGrade);
	}
}
