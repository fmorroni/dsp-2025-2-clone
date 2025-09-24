package edu.itba.class7.strategy;

@FunctionalInterface
public interface TaxCalculationStrategy {
	double calculateTax(double basePrice);
}
