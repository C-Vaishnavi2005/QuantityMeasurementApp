public class usecase3 {

    // Step 1: Enum for Units
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0);  // 1 inch = 1/12 feet

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }
    }

    // Step 2: Generic Quantity Length Class
    static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (feet)
        private double toFeet() {
            return unit.toFeet(value);
        }

        // Override equals
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Length other = (Length) obj;

            // Compare after conversion
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }
    }

    // Main method for testing
    public static void main(String[] args) {

        // Same unit comparison
        Length l1 = new Length(1.0, LengthUnit.FEET);
        Length l2 = new Length(1.0, LengthUnit.FEET);

        // Cross unit comparison
        Length l3 = new Length(12.0, LengthUnit.INCH);
        Length l4 = new Length(1.0, LengthUnit.FEET);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + l1.equals(l2) + ")");

        System.out.println("Input: 12.0 inch and 1.0 ft");
        System.out.println("Output: Equal (" + l3.equals(l4) + ")");
    }
}