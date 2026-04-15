import java.util.Objects;

/**
 * UC3: Generic Quantity Class for DRY Principle
 * Consolidated Feet and Inches into a single Quantity class using Enums.
 */
public class QuantityMeasurementApp {

    // Step 1: Define an Enum for Units with conversion factors relative to a base unit (Inches)
    public enum Unit {
        FEET(12.0),   // 1 Foot = 12 Inches
        INCHES(1.0);  // 1 Inch = 1 Inch (Base Unit)

        public final double conversionFactor;

        Unit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }
    }

    // Step 2: Generic Quantity class representing any length measurement
    public static class Quantity {
        private final double value;
        private final Unit unit;

        public Quantity(double value, Unit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            // 1. Same reference check
            if (this == obj) return true;

            // 2. Null and Type check
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            // 3. Convert both values to a common base unit (Inches) for comparison
            double value1 = this.value * this.unit.conversionFactor;
            double value2 = other.value * other.unit.conversionFactor;

            // 4. Compare double values using Double.compare()
            return Double.compare(value1, value2) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value * unit.conversionFactor);
        }
    }

    // Static helper method to improve readability in Main/Tests
    public static boolean compare(double val1, Unit unit1, double val2, Unit unit2) {
        Quantity q1 = new Quantity(val1, unit1);
        Quantity q2 = new Quantity(val2, unit2);
        return q1.equals(q2);
    }

    public static void main(String[] args) {
        System.out.println("--- UC3: Generic Quantity Measurement ---");

        // Feet to Inches comparison
        boolean feetToInches = compare(1.0, Unit.FEET, 12.0, Unit.INCHES);
        System.out.println("Input: 1.0 ft and 12.0 inches | Output: Equal (" + feetToInches + ")");

        // Same unit comparison
        boolean inchToInch = compare(1.0, Unit.INCHES, 1.0, Unit.INCHES);
        System.out.println("Input: 1.0 inch and 1.0 inch | Output: Equal (" + inchToInch + ")");

        // Inequality comparison
        boolean diffValues = compare(1.0, Unit.FEET, 1.0, Unit.INCHES);
        System.out.println("Input: 1.0 ft and 1.0 inch   | Output: Equal (" + diffValues + ")");
    }
}