public class Main {

    // Inner class representing the Feet measurement
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            // 1. Check for same reference (Reflexive)
            if (this == obj) {
                return true;
            }

            // 2. Check for null or different class type
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            // 3. Cast to Feet type safely
            Feet feet = (Feet) obj;

            // 4. Compare double values using Double.compare() for precision
            return Double.compare(feet.value, this.value) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    public static void main(String[] args) {
        // Example Usage
        Feet firstFeet = new Feet(1.0);
        Feet secondFeet = new Feet(1.0);
        Feet thirdFeet = new Feet(2.0);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + firstFeet.equals(secondFeet) + ")");

        System.out.println("\nInput: 1.0 ft and 2.0 ft");
        System.out.println("Output: Equal (" + firstFeet.equals(thirdFeet) + ")");
    }
}